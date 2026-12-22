# 1. Alcance y objetivos

## Problema

Las redes de scroll infinito están a un toque de distancia. Los bloqueadores habituales se pueden pausar o desactivar justo cuando más falta hacen.

## Objetivo general

Impedir el uso de X, Instagram, TikTok y YouTube en un móvil Android, de forma que el bloqueo solo termine al desinstalar ISB.

## Objetivos específicos

| ID | Objetivo | Se cumple cuando |
|---|---|---|
| O1 | Bloquear las apps | Ninguna de las cuatro se puede abrir |
| O2 | Bloquear la reinstalación | Una red recién instalada queda oculta en 10 segundos o menos |
| O3 | Bloquear las webs | Sus dominios no cargan en los navegadores del plan de pruebas |
| O4 | Resistir la desactivación | No hay forma de desactivar el bloqueo desde ISB ni desde los Ajustes del móvil, salvo desinstalar o restablecer |
| O5 | Permitir una salida limpia | Al desinstalar, el móvil recupera su estado sin restablecerlo |
| O6 | No estorbar | El resto de apps y webs sigue funcionando |

## Dentro del alcance

- App Android nativa en Java.
- Bloqueo de las cuatro redes, incluidas sus versiones Lite cuando existan.
- Filtro DNS local.
- Pantalla de estado y botón de desinstalación.
- APK generado por GitHub Actions.
- Documentación técnica y manual de instalación.

## Fuera del alcance

- iPhone, iPad y ordenadores.
- Otras redes sociales.
- Pausas, horarios, límites de tiempo o listas editables.
- Publicación en Google Play.
- Control remoto o supervisión de otra persona.
- Estadísticas de uso o recogida de datos.

## Supuestos

- Quien instala ISB es dueño del móvil y quiere el bloqueo.
- Dispone de un ordenador con ADB para la activación inicial.
- El móvil puede quedarse sin cuentas durante la activación.

## Restricciones

- Android no permite que una app normal oculte otras. Hace falta ser Device Owner.
- Solo puede haber una VPN activa por usuario, así que ISB no convive con otra VPN.
- Un restablecimiento de fábrica elimina ISB. Se mantiene como salida de emergencia.

## Entregables

1. Código fuente en Java.
2. APK instalable.
3. Documentación del proyecto y bitácora.
4. Manual de instalación, activación y desinstalación.
5. Informe de pruebas en un móvil real.
