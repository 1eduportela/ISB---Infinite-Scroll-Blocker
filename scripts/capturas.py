#!/usr/bin/env python3
"""Saca las capturas del manual en un emulador ya arrancado.

Uso: python3 scripts/capturas.py app-debug.apk carpeta_de_salida
"""
import pathlib
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

APP = "com.eduportela.isb"
SERVICE = f"{APP}/{APP}.AppBlockerService"
APK, OUT = sys.argv[1], pathlib.Path(sys.argv[2])
OUT.mkdir(parents=True, exist_ok=True)


def adb(*args, check=False):
    r = subprocess.run(["adb", *args], capture_output=True, text=True, check=check, timeout=180)
    return (r.stdout + r.stderr).strip()


def shell(cmd):
    return adb("shell", cmd)


def shot(name):
    time.sleep(2)
    png = subprocess.run(["adb", "exec-out", "screencap", "-p"], capture_output=True).stdout
    (OUT / f"{name}.png").write_bytes(png)
    texts = [n.get("text") or n.get("content-desc") for n in nodes()]
    print(f"[{name}]", " | ".join(t for t in texts if t)[:900], flush=True)


def nodes():
    # Mientras lee la pantalla, uiautomator pausa los servicios de accesibilidad: el texto
    # puede decir "No activo" aunque la imagen, tomada antes, muestre "Activo".
    for _ in range(4):
        shell("uiautomator dump /sdcard/ui.xml")
        xml = shell("cat /sdcard/ui.xml")
        start = xml.find("<?xml")
        if start >= 0:
            try:
                return list(ET.fromstring(xml[start:]).iter("node"))
            except ET.ParseError:
                pass
        time.sleep(2)
    return []


def tap(pattern, tries=6, scroll=False):
    """Toca el primer elemento cuyo texto cumple el patrón."""
    for _ in range(tries):
        for n in nodes():
            text = n.get("text") or n.get("content-desc") or ""
            if re.search(pattern, text, re.I):
                x1, y1, x2, y2 = map(int, re.findall(r"\d+", n.get("bounds")))
                shell(f"input tap {(x1 + x2) // 2} {(y1 + y2) // 2}")
                print("toca:", text[:80], flush=True)
                time.sleep(2)
                return True
        if scroll:
            shell("input swipe 540 1700 540 900 400")
        time.sleep(1)
    print("NO ENCONTRADO:", pattern, flush=True)
    return False


def spanish():
    adb("root")
    time.sleep(3)
    adb("wait-for-device")
    shell("setprop persist.sys.locale es-ES; setprop ctl.restart zygote")
    time.sleep(20)
    adb("wait-for-device")
    for _ in range(60):
        if shell("getprop sys.boot_completed") == "1" and "mCurrentFocus" in shell("dumpsys window"):
            break
        time.sleep(2)
    time.sleep(15)
    shell("input keyevent 82")
    shell("settings put global window_animation_scale 0")
    shell("settings put global transition_animation_scale 0")
    shell("settings put global animator_duration_scale 0")
    shell("settings put global heads_up_notifications_enabled 0")
    # Barra de estado limpia.
    shell("settings put global sysui_demo_allowed 1")
    demo = "am broadcast -a com.android.systemui.demo -e command"
    shell(f"{demo} enter; {demo} clock -e hhmm 1000; {demo} notifications -e visible false")
    print("idioma:", shell("getprop persist.sys.locale"), flush=True)


def open_isb():
    shell(f"am start -W -n {APP}/.MainActivity")
    time.sleep(2)


def settings(args):
    # Sin esto, Ajustes puede volver a mostrar la pantalla anterior.
    shell("am force-stop com.android.settings")
    shell(f"am start -W -a {args}")
    time.sleep(2)


def open_accessibility():
    settings("android.settings.ACCESSIBILITY_SETTINGS")


def app_info():
    settings(f"android.settings.APPLICATION_DETAILS_SETTINGS -d package:{APP}")


spanish()
print(adb("install", "-r", APK), flush=True)

# 1. Activar la VPN.
open_isb()
shot("01-inicio")
tap(r"^activar bloqueo$")
shot("02-aviso-vpn")
tap(r"^aceptar$|^ok$")
time.sleep(3)
shot("03-conexion-activa")

# 2. Accesibilidad, con el ajuste restringido que Android aplica a las apps externas.
shell(f"appops set {APP} ACCESS_RESTRICTED_SETTINGS deny")
print("appop:", shell(f"appops get {APP} ACCESS_RESTRICTED_SETTINGS"), flush=True)
open_accessibility()
tap(r"ISB", scroll=True)
shot("04-ajuste-restringido")
print("appop:", shell(f"appops get {APP} ACCESS_RESTRICTED_SETTINGS"), flush=True)
tap(r"^cerrar$|^aceptar$|^ok$", tries=2)
app_info()
shot("05-info-app")
tap(r"más opciones|more options")
shot("06-permitir-restringidos")
tap(r"restringid|restricted")
time.sleep(2)
shot("07-tras-permitir")
shell(f"appops set {APP} ACCESS_RESTRICTED_SETTINGS allow")

open_accessibility()
shot("08-accesibilidad")
tap(r"ISB", scroll=True)
shot("09-servicio")
tap(r"^usar|^use ")
shot("10-permitir-control")
tap(r"^permitir$|^allow$")
time.sleep(2)
shot("11-servicio-activo")
if SERVICE not in shell("settings get secure enabled_accessibility_services"):
    print("AVISO: activado por orden, no por pantalla", flush=True)
    shell(f"settings put secure enabled_accessibility_services {SERVICE}")
    shell("settings put secure accessibility_enabled 1")
    time.sleep(3)
open_isb()
shot("12-todo-activo")

# 3. Una red bloqueada.
settings("android.settings.VPN_SETTINGS")
shot("13-ajustes-vpn")
tap(r"^ajustes$|^configuración$|^settings$", tries=2)
shot("13b-opciones-vpn")
if "package:" in shell("pm path com.google.android.youtube"):
    shell("monkey -p com.google.android.youtube -c android.intent.category.LAUNCHER 1")
    for i in range(12):
        png = subprocess.run(["adb", "exec-out", "screencap", "-p"], capture_output=True).stdout
        (OUT / f"14-app-cerrada-{i:02d}.png").write_bytes(png)

# 4. DNS privado que evita el filtro.
shell("settings put global private_dns_specifier dns.example")
shell("settings put global private_dns_mode hostname")
open_isb()
shot("15-dns-privado")
