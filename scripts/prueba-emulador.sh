#!/usr/bin/env bash
# Prueba de extremo a extremo en un emulador ya arrancado.
set -u
APP=com.eduportela.isb
APK=${1:-app-debug.apk}
fallos=0

resuelve() { adb shell "ping -c 1 -W 2 $1 2>&1" | grep -q "^PING"; }
espera() { # intentos, orden...
    local n=$1; shift
    for _ in $(seq "$n"); do "$@" && return 0; sleep 2; done
    return 1
}
no_resuelve() { ! resuelve "$1"; }
comprueba() { # texto, orden...
    local texto=$1; shift
    if "$@"; then echo "OK    $texto"; else echo "FALLO $texto"; fallos=$((fallos + 1)); fi
}
vpn_activa() { adb shell dumpsys activity services $APP | grep -q "isForeground=true"; }
foco() { adb shell dumpsys activity activities | grep -E "mResumedActivity|ResumedActivity:" | head -1; }

adb install -r "$APK" || exit 1

echo "== Sin bloqueo =="
comprueba "wikipedia.org resuelve" espera 20 resuelve wikipedia.org
comprueba "instagram.com resuelve" espera 5 resuelve instagram.com

echo "== Activar VPN =="
adb shell appops set $APP ACTIVATE_VPN allow
adb shell am start -W -n $APP/.MainActivity
comprueba "servicio en primer plano" espera 15 vpn_activa
sleep 3
for host in x.com www.instagram.com www.tiktok.com www.youtube.com; do
    comprueba "$host bloqueado" espera 5 no_resuelve $host
done
for host in wikipedia.org www.google.com netflix.com; do
    comprueba "$host permitido" espera 5 resuelve $host
done

echo "== Cierre de apps =="
if adb shell pm path com.google.android.youtube | grep -q package; then
    adb shell settings put secure enabled_accessibility_services $APP/$APP.AppBlockerService
    adb shell settings put secure accessibility_enabled 1
    sleep 5
    adb shell monkey -p com.google.android.youtube -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1
    sleep 8
    foco
    youtube_cerrado() { ! foco | grep -q com.google.android.youtube; }
    comprueba "YouTube se cierra" espera 5 youtube_cerrado
else
    echo "OMITIDO: este emulador no trae YouTube"
fi

echo "== Registro de ISB =="
adb logcat -d -s ISB:* AndroidRuntime:E | tail -40
echo "Fallos: $fallos"
[ "$fallos" -eq 0 ]
