# 1. Alcance y objetivos

## Problema

Las redes de scroll infinito están a un toque de distancia. Los bloqueadores habituales se pueden pausar o desactivar justo cuando más falta hacen.

## Objetivo general

Impedir el uso de X, Instagram, TikTok y YouTube en un móvil Android, con una instalación sencilla: instalar, abrir y aceptar.

## Objetivos específicos

| ID | Objetivo | Se cumple cuando |
|---|---|---|
| O1 | Bloquear las apps | Se cierran al abrirlas y no cargan contenido nuevo |
| O2 | Frenar la reinstalación | Al instalar una red, ISB propone desinstalarla y no la deja usar |
| O3 | Bloquear las webs | Sus dominios no cargan en los navegadores del plan de pruebas |
| O4 | No facilitar la desactivación | ISB no ofrece ninguna forma de pausar. Se acepta que Ajustes sí la permite (D-02) |
| O5 | Permitir una salida limpia | Se desinstala como cualquier app y no deja rastro |
| O6 | No estorbar | El resto de apps y webs sigue funcionando |

## Dentro del alcance

- App Android nativa en Java.
- Bloqueo de las cuatro redes, incluidas sus versiones Lite cuando existan.
- Filtro DNS local.
- Pantalla de activación y estado.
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

## Restricciones

- Android no permite que una app normal oculte otras, impida instalarlas o evite que le quiten permisos. Eso exige Device Owner, descartado en D-02.
- Solo puede haber una VPN activa por usuario, así que ISB no convive con otra VPN.

## Entregables

1. Código fuente en Java.
2. APK instalable.
3. Documentación del proyecto y bitácora.
4. Manual de instalación y uso.
5. Informe de pruebas en un móvil real.
