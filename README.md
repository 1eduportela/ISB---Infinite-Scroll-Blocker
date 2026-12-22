# ISB - Infinite Scroll Blocker

Aplicación Android nativa, escrita en Java, que bloquea X, Instagram, TikTok y YouTube en el móvil donde se instala. Bloquea sus apps, su reinstalación y sus webs. No tiene pausas ni excepciones: la única salida prevista es desinstalar ISB.

> **Estado:** fase 1, planificación. Todavía no hay código ni APK.

## Cómo funcionará

| Capa | Qué hace | Mecanismo de Android |
|---|---|---|
| Apps | Oculta las redes instaladas | `DevicePolicyManager.setApplicationHidden` |
| Instalación | Vuelve a ocultarlas si se reinstalan | Detección de `PACKAGE_ADDED` y revisión periódica |
| Web | Impide resolver sus dominios | `VpnService` local con filtro DNS |
| Protección | Evita que se desactive el bloqueo | Device Owner y restricciones de usuario |

El filtro funciona dentro del móvil. ISB no usa servidores propios ni envía datos de navegación a sus autores.

## Antes de instalar

- ISB necesita ser **Device Owner**. Se activa por ADB desde un ordenador y el móvil no puede tener cuentas configuradas, lo que suele obligar a restablecerlo de fábrica.
- Haz una copia de seguridad antes.
- Prueba primero en un emulador o en un móvil secundario.

## Documentación

1. [Alcance y objetivos](docs/01-alcance-y-objetivos.md)
2. [Requisitos](docs/02-requisitos.md)
3. [EDT](docs/03-edt.md)
4. [Cronograma e hitos](docs/04-cronograma.md)
5. [Riesgos](docs/05-riesgos.md)
6. [Arquitectura](docs/06-arquitectura.md)
7. [Plan de pruebas](docs/07-plan-de-pruebas.md)
8. [Registro de decisiones](docs/08-decisiones.md)

El avance de cada commit está en la [bitácora](BITACORA.md).

## Forma de trabajo

- Cada commit añade su entrada en `BITACORA.md`.
- Los mensajes siguen el formato `tipo: descripción`, con los tipos `docs`, `feat`, `fix`, `test`, `build` y `refactor`.
- Un cambio de alcance actualiza también los requisitos, la EDT y el registro de decisiones.

## Licencia

Pendiente de decidir. Mientras no haya una, se reservan todos los derechos.
