# 8. Registro de decisiones

| ID | Decisión | Motivo | Estado |
|---|---|---|---|
| D-01 | Java como lenguaje | Petición del propietario, que ya lo conoce | Confirmada |
| D-02 | Usar Device Owner. Alternativa propuesta: dos modos, básico sin él y reforzado con él | Sin él, el bloqueo se puede quitar desde Ajustes | **Pendiente de confirmar** |
| D-03 | Bloquear X, Instagram, TikTok y YouTube, sin lista editable | Petición del propietario | Confirmada |
| D-04 | Sin pausas; la única salida prevista es desinstalar | Petición del propietario | Confirmada |
| D-05 | Compilar en GitHub Actions | El entorno de desarrollo de Claude no puede descargar el SDK de Android | Propuesta |
| D-06 | Android 8 (API 26) como versión mínima | El propietario usa Android 15 y pide compatibilidad con varias versiones | Confirmada la compatibilidad; mínimo propuesto |
| D-07 | Bloquear `googlevideo.com`, aunque YouTube Music deje de funcionar | Es el dominio que sirve los vídeos de YouTube | Confirmada |
| D-08 | Permitir el restablecimiento de fábrica | Salida de emergencia si ISB falla | Propuesta |
| D-09 | VPN con filtro solo de DNS | Menos complejidad y consumo que tratar todo el tráfico | Propuesta |
| D-10 | Incluir en el repositorio una clave de firma solo para pruebas | Sin ella, cada APK tendría una firma distinta y no se podría actualizar. Es pública, así que no sirve para la versión 1.0 | Propuesta |

## Alternativas descartadas

- **Servicio de accesibilidad:** se puede desactivar en Ajustes y depende del diseño de Play Store.
- **Prohibir todas las instalaciones:** impediría instalar cualquier otra app.
- **Kotlin:** es la opción habitual hoy, pero se prefirió Java.
