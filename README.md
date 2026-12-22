# ISB - Infinite Scroll Blocker

Aplicación Android nativa, escrita en Java, que bloquea X, Instagram, TikTok y YouTube en el móvil donde se instala. Se instala, se abre y se acepta: no necesita ordenador ni restablecer el móvil.

> **Estado:** versión 0.4.0, de desarrollo. Pendiente de probar en un móvil real.

Compatible con Android 8 (API 26) o superior.

## Instalación

1. En GitHub, abre **Actions**, entra en la última ejecución correcta y descarga `isb-release-apk`. Es un ZIP con el APK dentro. No uses `isb-debug-apk`: es solo para pruebas y su firma es pública.
2. Instala el APK y abre ISB.
3. Pulsa **Activar bloqueo** y acepta la VPN. Desde ese momento las cuatro redes se quedan sin conexión.
4. Recomendado: pulsa **Abrir Accesibilidad** y activa ISB, para que además cierre las apps al abrirlas.

En Android 13 o superior, el paso 4 puede mostrar "Ajuste restringido". Ve a Ajustes > Aplicaciones > ISB > menú ⋮ > **Permitir ajustes restringidos** y repítelo.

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

El avance de cada commit está en la [bitácora](BITACORA.md).

## Forma de trabajo

- Cada commit añade su entrada en `BITACORA.md`.
- Los mensajes siguen el formato `tipo: descripción`, con los tipos `docs`, `feat`, `fix`, `test`, `build` y `refactor`.
- Un cambio de alcance actualiza también los requisitos, la EDT y el registro de decisiones.
- Para compilar en tu ordenador: `./gradlew assembleDebug`, con JDK 17 y el SDK de Android.

## Licencia

Pendiente de decidir. Mientras no haya una, se reservan todos los derechos.
