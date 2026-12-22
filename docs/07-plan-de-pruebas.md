# 7. Plan de pruebas

## Niveles

| Nivel | Qué cubre | Dónde |
|---|---|---|
| Unitarias | Coincidencia de dominios y paquetes DNS | GitHub Actions, en cada commit |
| Emulador | Device Owner, apps ocultas y desinstalación | Android Studio |
| Móvil real | Plan completo, batería y uso diario | Móvil secundario, después el definitivo |

## Casos de aceptación

| ID | Prueba | Resultado esperado | Requisito | Estado |
|---|---|---|---|---|
| PR-01 | Activar ISB con las cuatro redes instaladas | Desaparecen y no se pueden abrir | RF-01 | Pendiente |
| PR-02 | Instalar una red desde Play Store | Queda oculta en 10 segundos o menos | RF-02 | Pendiente |
| PR-03 | Instalar una red desde un APK | Queda oculta en 10 segundos o menos | RF-02 | Pendiente |
| PR-04 | Pulsar "Desinstalar" y completar el proceso | ISB desaparece y las redes vuelven a funcionar | RF-11 | Pendiente |
| PR-05 | Abrir las cuatro webs en Chrome, Firefox y el navegador del fabricante | No cargan | RF-04, RF-08 | Pendiente |
| PR-06 | Usar Netflix, Gmail, WhatsApp, Google Maps y la app del banco | Funcionan con normalidad | RF-05 | Pendiente |
| PR-07 | Reiniciar el móvil | El bloqueo vuelve sin abrir ISB | RF-03, RNF-06 | Pendiente |
| PR-08 | Intentar desactivar la VPN o cambiar el DNS privado | Ajustes no lo permite | RF-06, RF-07 | Pendiente |
| PR-09 | Forzar la detención o borrar los datos de ISB | Ajustes no lo permite | RF-06 | Pendiente |
| PR-10 | Entrar en modo seguro o crear otro usuario | No es posible | RF-13 | Pendiente |
| PR-11 | Cambiar entre wifi y datos móviles | Internet y bloqueo siguen funcionando | RF-05 | Pendiente |
| PR-12 | Usar el móvil 24 horas | Menos de un 5 % de batería atribuido a ISB | RNF-05 | Pendiente |

## Casos unitarios mínimos

- `x.com`, `www.x.com` y `X.COM` se bloquean.
- `netflix.com`, `notx.com` y `x.com.ejemplo.org` no se bloquean.
- Un paquete DNS incompleto o mal formado no detiene el servicio.

## Criterio para publicar la versión 1.0

Todos los casos superados en el móvil definitivo y ningún fallo abierto que deje el móvil sin internet o impida desinstalar.
