# 7. Plan de pruebas

## Niveles

| Nivel | Qué cubre | Dónde |
|---|---|---|
| Unitarias | Coincidencia de dominios y paquetes DNS | GitHub Actions, en cada commit |
| Emulador | VPN, dominios bloqueados y permitidos, y cierre de YouTube si está instalado, en API 26, 30 y 35 | GitHub Actions, en cada commit |
| Móvil real | Plan completo, batería y uso diario | Móvil secundario, después el definitivo |

## Casos de aceptación

| ID | Prueba | Resultado esperado | Requisito | Estado |
|---|---|---|---|---|
| PR-01 | Abrir cada una de las cuatro apps | Se cierran al momento | RF-01 | Superada según el propietario |
| PR-02 | Instalar una red desde Play Store | ISB propone desinstalarla y no la deja usar | RF-02 | Pendiente |
| PR-03 | Activar solo la VPN y abrir las cuatro apps | No cargan contenido nuevo | RF-04 | Pendiente |
| PR-04 | Desinstalar ISB | Todo vuelve a funcionar | RF-11 | Pendiente |
| PR-05 | Abrir las cuatro webs en Chrome, Firefox y el navegador del fabricante | No cargan | RF-04, RF-08 | Superada según el propietario; falta anotar qué navegadores |
| PR-06 | Usar Netflix, Gmail, WhatsApp, Google Maps y la app del banco | Funcionan con normalidad | RF-05 | Sin problemas según el propietario; falta anotar qué apps |
| PR-07 | Reiniciar el móvil | El bloqueo vuelve sin abrir ISB | RF-03, RNF-06 | Superada según el propietario |
| PR-08 | Poner un DNS privado a mano | ISB lo avisa en pantalla | RF-07 | Superada en emulador (API 35); falta en móvil |
| PR-09 | Activar "VPN siempre activada" en Ajustes | Internet y bloqueo siguen funcionando | RF-06 | Pendiente |
| PR-10 | Instalar desde cero siguiendo solo la pantalla | Queda activo sin ayuda ni ordenador | RF-12 | **No superada:** hizo falta ayuda para descargar, instalar y activar accesibilidad |
| PR-11 | Cambiar entre wifi y datos móviles | Internet y bloqueo siguen funcionando | RF-05 | Pendiente |
| PR-12 | Usar el móvil 24 horas | Menos de un 5 % de batería atribuido a ISB | RNF-05 | Pendiente |
| PR-13 | Usar una red cuyo DNS admite cifrado, con ISB activa | Las consultas permitidas salen cifradas | RF-05 | Pendiente |

Estados del móvil real: Android 15, 2026-12-22. El propietario comunicó que lo había probado todo y funcionaba, sin detallar cada caso. Siguen pendientes los que no se le habían pedido o necesitan más tiempo.

## Resultados automáticos de la versión 0.4.0

Ejecución [51184821471](https://github.com/1eduportela/ISB---Infinite-Scroll-Blocker/actions/runs/51184821471), en API 26, 30 y 35, con el APK de pruebas:

| Comprobación | Resultado |
|---|---|
| `x.com`, `www.instagram.com`, `www.tiktok.com` y `www.youtube.com` no resuelven | Correcto |
| `wikipedia.org`, `www.google.com` y `netflix.com` resuelven | Correcto |
| YouTube no queda en pantalla al abrirlo | Correcto. Las capturas del 2026-12-26 en API 35 confirman que se abre y se cierra |
| 7 pruebas unitarias | Correcto |
| El APK de publicación lleva la firma privada | Correcto |

## Casos unitarios mínimos

- `x.com`, `www.x.com` y `X.COM` se bloquean.
- `netflix.com`, `notx.com` y `x.com.ejemplo.org` no se bloquean.
- Un paquete DNS incompleto o mal formado no detiene el servicio.

## Criterio para publicar la versión 1.0

Todos los casos superados en el móvil definitivo y ningún fallo abierto que deje el móvil sin internet o impida desinstalar.
