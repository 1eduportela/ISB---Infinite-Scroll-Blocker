# 12. Manual de uso

Para ISB 0.4.0. Las capturas son de un emulador con Android 15 en español. En tu móvil, los nombres y el aspecto pueden cambiar según la marca.

**Contenido:** [Instalar](#1-instalar) · [Activar el bloqueo](#2-activar-el-bloqueo) · [Activar el cierre de apps](#3-activar-el-cierre-de-apps) · [Comprobar](#4-comprobar-que-funciona) · [Uso diario](#5-uso-diario) · [Problemas con los permisos](#6-problemas-con-los-permisos) · [Desinstalar](#7-desinstalar) · [Registro de problemas](#8-registro-de-problemas)

## 1. Instalar

1. En el navegador, con tu sesión de GitHub iniciada, abre [Actions](https://github.com/1eduportela/ISB---Infinite-Scroll-Blocker/actions/workflows/android.yml?query=branch%3Amain) y entra en la última ejecución correcta.
2. Baja hasta **Artifacts** y toca **isb-release-apk**. Se descarga al tocar el nombre; no hay otro botón.
3. Abre el ZIP desde la app Archivos, extráelo y toca **app-release.apk**.
4. Si Android no permite instalar desde esa app, pulsa **Ajustes**, activa el permiso y vuelve atrás.
5. Pulsa **Instalar**. Si Play Protect avisa, mira el [problema 1](#1-google-play-protect-bloquea-la-instalación).

Las versiones nuevas se instalan encima, sin desinstalar la anterior.

## 2. Activar el bloqueo

Abre ISB, pulsa **Activar bloqueo** y después **Aceptar**. El apartado 1 pasa a **Activo**.

| Antes | Aviso de Android | Después |
|---|---|---|
| <img src="img/01-inicio.png" width="230" alt="Pantalla inicial de ISB con las dos capas sin activar"> | <img src="img/02-aviso-vpn.png" width="230" alt="Aviso de Android para aceptar la conexión VPN"> | <img src="img/03-conexion-activa.png" width="230" alt="ISB con la conexión cortada y activa"> |

Android advierte de que una VPN puede controlar el tráfico. La de ISB es local y solo recibe los nombres de las webs, no lo que haces en ellas. Lo explica el documento de [seguridad](10-seguridad.md).

Con este paso, X, Instagram, TikTok y YouTube ya se quedan sin conexión.

## 3. Activar el cierre de apps

Es opcional, pero recomendable: cierra las cuatro apps en cuanto se abren y propone desinstalarlas si se instalan.

### Paso A. Intentarlo por primera vez

En ISB pulsa **Abrir Accesibilidad** y toca **ISB: cerrar redes sociales**. Lo normal es que Android 13 o superior lo deniegue la primera vez, porque ISB no viene de Play Store. **Ese intento es necesario:** sin él no aparece la opción del paso B.

| La opción de ISB | Android la deniega |
|---|---|
| <img src="img/08-accesibilidad.png" width="230" alt="Ajustes de accesibilidad con ISB en aplicaciones descargadas"> | <img src="img/04-ajuste-restringido.png" width="230" alt="Aviso: se ha denegado el acceso a la aplicación"> |

Pulsa **Aceptar**. Si no sale el aviso, pasa directamente al paso C.

### Paso B. Permitir los ajustes restringidos

Ve a **Ajustes > Aplicaciones > ISB**, toca el menú **⋮** de arriba a la derecha y elige **Permitir ajustes restringidos**. Puede pedirte el PIN o la huella.

| Información de la aplicación | Menú ⋮ |
|---|---|
| <img src="img/05-info-app.png" width="230" alt="Información de la aplicación ISB con el menú de tres puntos"> | <img src="img/06-permitir-restringidos.png" width="230" alt="Opción Permitir ajustes restringidos"> |

### Paso C. Activarlo

Vuelve a **Accesibilidad > ISB: cerrar redes sociales**, activa el interruptor de arriba y pulsa **Permitir**.

| Interruptor | Confirmación | Resultado en ISB |
|---|---|---|
| <img src="img/09-servicio.png" width="230" alt="Interruptor del servicio de ISB desactivado"> | <img src="img/10-permitir-control.png" width="230" alt="Android pide confirmar el control total del dispositivo"> | <img src="img/12-todo-activo.png" width="230" alt="ISB con las dos capas activas"> |

**El aviso de "control total" asusta, y es normal.** Android muestra el mismo texto para cualquier servicio de accesibilidad, use lo que use. ISB tiene desactivada la lectura de pantalla y solo recibe avisos de las cuatro redes. Se puede comprobar en [`app_blocker.xml`](../app/src/main/res/xml/app_blocker.xml) y [`AppBlockerService.java`](../app/src/main/java/com/eduportela/isb/AppBlockerService.java).

No actives **Acceso directo**: no hace falta y permitiría apagarlo sin querer.

### Al terminar

- Si pausaste Play Protect, **vuelve a activarlo**.
- Quita al navegador y a Archivos el permiso de instalar aplicaciones desconocidas.

## 4. Comprobar que funciona

1. En ISB, los dos apartados están en **Activo**.
2. `instagram.com` no carga en el navegador.
3. Al abrir una de las cuatro apps, el móvil vuelve a la pantalla de inicio.
4. Otras webs y apps, como WhatsApp o la del banco, funcionan.
5. Tras reiniciar, el bloqueo vuelve solo. Puede tardar un minuto.

## 5. Uso diario

No hay que hacer nada. ISB no tiene botón de pausa a propósito.

**Recomendado: VPN siempre activada.** Android volverá a conectar ISB si se detiene. En los ajustes de VPN, toca el engranaje de ISB y activa **VPN siempre activada**.

| Ajustes de VPN | Opciones de ISB |
|---|---|
| <img src="img/13-ajustes-vpn.png" width="230" alt="Ajustes de VPN con ISB conectada"> | <img src="img/13b-opciones-vpn.png" width="230" alt="Opciones VPN siempre activada y Bloquear conexiones sin VPN"> |

> **No actives "Bloquear conexiones sin VPN".** Te quedarías sin internet, porque ISB solo gestiona los nombres de las webs y no el resto del tráfico.

**Lo que también deja de funcionar:** YouTube Music y los vídeos de YouTube incrustados en otras webs.

## 6. Problemas con los permisos

La columna "Estado" distingue lo que ya ha pasado de lo que se prevé.

| Nº | Problema | Estado |
|---|---|---|
| 1 | Google Play Protect bloquea la instalación | Ocurrió en un móvil real |
| 2 | Android deniega la accesibilidad | Ocurrió en un móvil real y se reproduce en el emulador |
| 3 | No aparece "Permitir ajustes restringidos" | Previsto |
| 4 | La accesibilidad se desactiva sola | Previsto |
| 5 | La conexión pasa a "No activo" | Previsto |
| 6 | Sale el aviso del DNS privado | Reproducido en el emulador |
| 7 | El móvil se queda sin internet | Previsto |
| 8 | "Aplicación no instalada" al actualizar | Previsto |

### 1. Google Play Protect bloquea la instalación

**Por qué:** ISB no viene de Play Store y usa accesibilidad, un permiso del que abusan muchas apps maliciosas.

1. Toca **Más detalles > Instalar de todas formas**.
2. Si no existe esa opción, en Play Store > tu foto > **Play Protect** > ⚙️, desactiva el análisis, instala ISB y **reactívalo enseguida**.
3. En Samsung puede ser el **Bloqueador automático**, en Ajustes > Seguridad y privacidad. Se hace igual: desactivar, instalar y reactivar.

Hazlo solo con el APK de este repositorio. Si usas la Protección avanzada de Google, no la quites para instalar ISB.

### 2. Android deniega la accesibilidad

**Mensaje:** "Se ha denegado el acceso a la aplicación" o "Ajuste restringido", según la versión.

**Por qué:** desde Android 13, las apps de fuera de Play Store no pueden usar accesibilidad sin un permiso extra.

**Solución:** los [pasos A, B y C](#3-activar-el-cierre-de-apps), en ese orden. Al desinstalar ISB el permiso se pierde y hay que repetirlos.

### 3. No aparece "Permitir ajustes restringidos"

1. Intenta activar la accesibilidad una vez, cierra el aviso y vuelve a entrar en la información de ISB.
2. Busca la opción al final de esa pantalla, porque algunas marcas la cambian de sitio.
3. Reinicia el móvil y repite.

### 4. La accesibilidad se desactiva sola

**Por qué:** ocurre al pulsar **Forzar detención** en ISB, y algunas marcas también lo hacen para ahorrar batería.

1. Actívala otra vez como en el [paso C](#paso-c-activarlo).
2. En Ajustes > Aplicaciones > ISB > **Batería**, elige **Sin restricciones** o la opción más parecida.
3. En esa misma pantalla, desactiva la gestión de aplicaciones sin usar, si aparece.

### 5. La conexión pasa a "No activo"

**Por qué:** solo puede haber una VPN a la vez. Si se conecta otra, como la del trabajo, Android desconecta ISB.

**Solución:** desconecta la otra VPN, abre ISB y pulsa **Activar bloqueo**. Para evitarlo, activa **VPN siempre activada**.

### 6. Sale el aviso del DNS privado

<img src="img/15-dns-privado.png" width="230" alt="Aviso de ISB: tienes un DNS privado que se salta el bloqueo">

**Por qué:** un DNS elegido a mano no pasa por ISB, así que las redes podrían cargar.

**Solución:** en los ajustes de red, busca **DNS privado** y elige **Automático**.

### 7. El móvil se queda sin internet

1. En las opciones de VPN de ISB, comprueba que **Bloquear conexiones sin VPN** está desactivado.
2. Si sigue igual, desconecta ISB un momento en los ajustes de VPN. Si vuelve internet, anótalo en el [registro](#8-registro-de-problemas).

### 8. "Aplicación no instalada" al actualizar

**Por qué:** la firma no coincide con la de la versión instalada. Solo es normal si tenías la versión de pruebas, `isb-debug-apk`.

**Solución:** si es ese caso, desinstala la anterior e instala `isb-release-apk`. Si no, **no sigas**: comprueba de dónde salió el APK y su [firma](10-seguridad.md#verificar-la-firma).

## 7. Desinstalar

Ve a Ajustes > Aplicaciones > ISB > **Desinstalar**. El bloqueo desaparece y las cuatro redes vuelven a funcionar. No hace falta quitar los permisos antes.

## 8. Registro de problemas

Cada problema nuevo se anota aquí y, si tiene solución, se añade al apartado 6.

| Fecha | Móvil y Android | Problema | Solución | Estado |
|---|---|---|---|---|
| 2026-12-22 | Android 15, modelo sin anotar | Google bloqueó la instalación | Problema 1 | Resuelto |
| 2026-12-22 | Android 15, modelo sin anotar | La accesibilidad no se dejaba activar tras reinstalar | Problema 2, causa probable | Resuelto |

Para avisar de uno, indica el modelo del móvil, la versión de Android, la de ISB (sale abajo en la app), el texto exacto del mensaje y en qué paso estabas. Si adjuntas una captura, revisa que no se vean datos personales: el repositorio es público.
