# 2. Requisitos

Prioridad: **M** imprescindible, **S** importante, **C** deseable.

## Funcionales

| ID | Requisito | Prioridad | Objetivo |
|---|---|---|---|
| RF-01 | Cerrar las apps de la lista en cuanto se abren | M | O1 |
| RF-02 | Detectar la instalación de una app de la lista y proponer desinstalarla | M | O2 |
| RF-03 | Recuperar el bloqueo al reiniciar el móvil o actualizar ISB | M | O1, O3 |
| RF-04 | Responder que no existen los dominios de la lista y sus subdominios | M | O3 |
| RF-05 | Reenviar el resto de consultas DNS sin modificarlas | M | O6 |
| RF-06 | Funcionar con la opción "VPN siempre activada" de Android | S | O4 |
| RF-07 | Avisar si hay un DNS privado que evita el filtro | M | O3 |
| RF-08 | Bloquear los proveedores comunes de DNS cifrado de los navegadores | S | O3 |
| RF-09 | Mostrar el estado de cada capa de protección | M | O4 |
| RF-10 | No ofrecer pausas, excepciones ni edición de la lista | M | O4 |
| RF-11 | Poder desinstalarse como cualquier app | M | O5 |
| RF-12 | Activarse solo con los permisos que Android pide en pantalla, sin ordenador | M | O1, O3 |

## No funcionales

| ID | Requisito | Verificación |
|---|---|---|
| RNF-01 | Código de la app en Java | Revisión del repositorio |
| RNF-02 | Android 8 (API 26) o superior | Compilación y pruebas |
| RNF-03 | Sin analítica, publicidad ni servidores propios | Revisión de código y permisos |
| RNF-04 | No guardar el historial de consultas DNS | Revisión de código |
| RNF-05 | Menos de un 5 % de batería al día atribuido a ISB | Medición durante 24 horas |
| RNF-06 | Recuperación automática tras reiniciar el móvil | Prueba PR-07 |
| RNF-07 | Pruebas unitarias del filtro y del análisis DNS | GitHub Actions |
| RNF-08 | Claves de firma de publicación fuera del repositorio | Revisión y `.gitignore` |

## Lista de bloqueo inicial

Los paquetes y dominios se comprobarán en un móvil real antes de la versión 1.0.

| Red | Paquetes | Dominios |
|---|---|---|
| X | `com.twitter.android`, `com.twitter.android.lite` | `x.com`, `twitter.com`, `twimg.com` |
| Instagram | `com.instagram.android`, `com.instagram.lite` | `instagram.com`, `cdninstagram.com`, `ig.me` |
| TikTok | `com.zhiliaoapp.musically`, `com.zhiliaoapp.musically.go`, `com.ss.android.ugc.trill` | `tiktok.com`, `tiktokv.com`, `tiktokcdn.com`, `tiktokcdn-eu.com` |
| YouTube | `com.google.android.youtube` | `youtube.com`, `youtu.be`, `youtube-nocookie.com`, `ytimg.com`, `googlevideo.com`, `youtubei.googleapis.com` |

**Regla de coincidencia:** se bloquea el dominio exacto o cualquier subdominio. No se busca texto suelto, porque `x.com` bloquearía también `netflix.com`.

**Efectos secundarios previstos**

- Los vídeos de YouTube incrustados en otras webs no cargarán.
- YouTube Music dejará de reproducir, porque comparte `googlevideo.com` (aceptado en D-07).
- `fbcdn.net` no se bloquea, porque Facebook también lo usa.
