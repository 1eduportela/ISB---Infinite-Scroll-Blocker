# 8. Registro de decisiones

| ID | Decisión | Motivo | Estado |
|---|---|---|---|
| D-01 | Java como lenguaje | Petición del propietario, que ya lo conoce | Confirmada |
| D-02 | No usar Device Owner. ISB funciona con VPN y accesibilidad | El propietario prioriza instalar y que funcione. Se acepta que el bloqueo se puede quitar desde Ajustes | Confirmada |
| D-03 | Bloquear X, Instagram, TikTok y YouTube, sin lista editable | Petición del propietario | Confirmada |
| D-04 | Sin pausas ni excepciones dentro de ISB | Petición del propietario; condicionada por D-02 | Confirmada |
| D-05 | Compilar en GitHub Actions | El entorno de desarrollo de Claude no puede descargar el SDK de Android | Propuesta |
| D-06 | Android 8 (API 26) como versión mínima | El propietario usa Android 15 y pide compatibilidad con varias versiones | Confirmada la compatibilidad; mínimo propuesto |
| D-07 | Bloquear `googlevideo.com`, aunque YouTube Music deje de funcionar | Es el dominio que sirve los vídeos de YouTube | Confirmada |
| D-08 | La VPN basta para bloquear; la accesibilidad es un segundo paso recomendado | Un solo toque deja el bloqueo activo, y Android dificulta la accesibilidad en apps de fuera de Play Store | Propuesta |
| D-09 | VPN con filtro solo de DNS | Menos complejidad y consumo que tratar todo el tráfico | Propuesta |
| D-10 | Incluir en el repositorio una clave de firma solo para pruebas | Sin ella, cada APK tendría una firma distinta y no se podría actualizar. Es pública, así que no sirve para el uso diario | Sustituida por D-12 |
| D-11 | Devolver a Android las consultas permitidas en lugar de enviarlas ISB | Idea del propietario. Conserva el cifrado que Android usaría sin ISB y evita depender de un proveedor externo | Confirmada |
| D-12 | Firmar los APK de uso diario con una clave privada del propietario, guardada en los secretos de GitHub | La clave de pruebas es pública y permitiría una actualización falsa | Confirmada |
| D-13 | Publicar los APK en Releases | Descarga directa desde el móvil, sin ZIP ni inicio de sesión. Serían públicos, como el repositorio | **Pendiente de confirmar** |

## Alternativas descartadas

- **Device Owner:** es lo único que impediría quitar el bloqueo, pero exige un ordenador y un móvil sin cuentas.
- **Leer la pantalla de Play Store para cerrarla:** es frágil y obligaría a dar a ISB acceso al contenido de la pantalla.
- **Kotlin:** es la opción habitual hoy, pero se prefirió Java.
