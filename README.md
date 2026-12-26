# ISB - Infinite Scroll Blocker

Aplicación Android nativa, escrita en Java, que bloquea X, Instagram, TikTok y YouTube en el móvil donde se instala. Se instala, se abre y se acepta: no necesita ordenador ni restablecer el móvil.

> **Estado:** versión 0.4.0. Supera las pruebas automáticas en Android 8, 11 y 15. Funciona en un móvil real con Android 15; faltan algunas pruebas para la 1.0.

Compatible con Android 8 (API 26) o superior.

## Instalación

1. En el navegador, con la sesión de GitHub iniciada, abre **Actions**, entra en la última ejecución correcta de `main` y toca **isb-release-apk**, al final de la página. Es un ZIP con el APK dentro. No uses `isb-debug-apk`: es solo para pruebas y su firma es pública.
2. Instala `app-release.apk` y abre ISB. Play Protect puede avisar por no venir de Play Store: **Más detalles > Instalar de todas formas**.
3. Pulsa **Activar bloqueo** y acepta la VPN. Desde ese momento las cuatro redes se quedan sin conexión.
4. Recomendado: pulsa **Abrir Accesibilidad** y activa ISB, para que además cierre las apps al abrirlas.

**Con capturas y solución de problemas:** [manual de uso](docs/12-manual-de-uso.md).

Las versiones siguientes se instalan encima, sin desinstalar.

**Si Accesibilidad no se deja activar** (Android 13 o superior): inténtalo una vez, cierra el aviso, ve a Ajustes > Aplicaciones > ISB > menú ⋮ > **Permitir ajustes restringidos** y repítelo. Los demás problemas con permisos están en el [manual](docs/12-manual-de-uso.md#6-problemas-con-los-permisos).

## Seguridad

ISB está hecha para hacer poco y poder comprobarse:

- **No ve tus contraseñas ni tus mensajes.** Solo recibe consultas DNS, es decir, nombres de webs. El resto del tráfico va directo de cada app a su servidor.
- **No tiene servidores ni recoge datos.** Tampoco guarda las webs consultadas.
- **No lee la pantalla.** La accesibilidad solo le avisa cuando se abre una de las cuatro redes.
- **Respeta el cifrado del DNS.** Desde Android 10 devuelve a Android todo lo que no bloquea, para que lo trate como siempre.
- **Está firmada con una clave privada**, así que nadie más puede publicar una actualización válida.
- **El código es público** y se puede revisar.

No ha pasado una auditoría independiente y ninguna app elimina todos los riesgos. Los límites, los permisos y la huella de la firma están en [Seguridad](docs/10-seguridad.md).

## Cómo funciona

| Capa | Qué hace | Mecanismo de Android |
|---|---|---|
| Conexión | Impide encontrar los servidores de las redes, en web y en app | `VpnService` local con filtro DNS |
| Apps | Las cierra al abrirse y propone desinstalarlas si se instalan | `AccessibilityService` |

El filtro funciona dentro del móvil. ISB no usa servidores propios, no guarda las webs consultadas y no puede leer la pantalla.

## Límites

- ISB no ofrece pausas, pero **se puede desactivar desde los Ajustes de Android**. Es el precio de una instalación sencilla (decisión D-02).
- No impide pulsar "Instalar" en Play Store. Si se instala una red, propone desinstalarla y no la deja usar.
- No funciona a la vez que otra VPN.
- "Bloquear conexiones sin VPN", en los ajustes de Android, debe quedar desactivado: con ISB cortaría internet.
- Un DNS privado elegido a mano evita el bloqueo. ISB lo avisa.
- YouTube Music y los vídeos de YouTube incrustados en otras webs dejan de funcionar.

## Documentación

1. [Alcance y objetivos](docs/01-alcance-y-objetivos.md)
2. [Requisitos](docs/02-requisitos.md)
3. [EDT](docs/03-edt.md)
4. [Cronograma e hitos](docs/04-cronograma.md)
5. [Riesgos](docs/05-riesgos.md)
6. [Arquitectura](docs/06-arquitectura.md)
7. [Plan de pruebas](docs/07-plan-de-pruebas.md)
8. [Registro de decisiones](docs/08-decisiones.md)
9. [Firma de la aplicación](docs/09-firma.md)
10. [Seguridad](docs/10-seguridad.md)
11. [Lecciones aprendidas](docs/11-lecciones-aprendidas.md)
12. [Manual de uso](docs/12-manual-de-uso.md)

El avance de cada commit está en la [bitácora](BITACORA.md).

## Forma de trabajo

- Cada commit añade su entrada en `BITACORA.md`.
- Los mensajes siguen el formato `tipo: descripción`, con los tipos `docs`, `feat`, `fix`, `test`, `build` y `refactor`.
- Un cambio de alcance actualiza también los requisitos, la EDT y el registro de decisiones.
- Para compilar en tu ordenador: `./gradlew assembleDebug`, con JDK 17 y el SDK de Android.

## Licencia

Pendiente de decidir. Mientras no haya una, se reservan todos los derechos.
