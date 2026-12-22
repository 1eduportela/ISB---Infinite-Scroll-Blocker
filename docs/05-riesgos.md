# 5. Riesgos

Probabilidad (P) e impacto (I): 1 bajo, 2 medio, 3 alto. Nivel = P x I.

| ID | Riesgo | P | I | Nivel | Respuesta |
|---|---|---|---|---|---|
| R-01 | El bloqueo se desactiva desde Ajustes en un momento de impulso | 3 | 2 | 6 | Aceptado en D-02; ISB no ofrece pausas propias |
| R-02 | Un navegador usa DNS cifrado propio y evita el filtro | 3 | 2 | 6 | Bloqueo de proveedores conocidos y prueba por navegador |
| R-03 | El fabricante cierra el servicio en segundo plano | 2 | 3 | 6 | Servicio en primer plano, "VPN siempre activada" y prueba de 24 horas |
| R-04 | Android restringe la accesibilidad en apps de fuera de Play Store | 3 | 2 | 6 | La VPN funciona sin ella; la pantalla explica cómo permitirla. **Ha ocurrido** en el móvil del propietario |
| R-05 | Un fallo del filtro deja el móvil sin internet | 2 | 3 | 6 | Pruebas unitarias del analizador DNS y paso libre del tráfico que no es DNS |
| R-06 | Las redes cambian de dominio o de paquete | 2 | 2 | 4 | Lista en un único archivo y actualización del APK |
| R-07 | Se accede mediante clientes alternativos o webs intermediarias | 2 | 2 | 4 | Limitación documentada; ampliar la lista si ocurre |
| R-08 | Se bloquean servicios ajenos por dominios compartidos | 2 | 2 | 4 | Coincidencia por dominio completo y prueba PR-06 |
| R-09 | Se pierde la clave de firma y no se puede actualizar | 1 | 3 | 3 | Copia segura en manos del propietario |
| R-10 | Una versión nueva de Android cambia estas políticas | 1 | 3 | 3 | Repetir el plan de pruebas antes de actualizar |
| R-11 | Una app usa direcciones guardadas y sigue conectando | 2 | 2 | 4 | Cierre de apps con accesibilidad |
| R-12 | En Android 8 y 9 las consultas DNS salen sin cifrar | 1 | 2 | 2 | Limitación documentada |
| R-14 | Play Protect o el fabricante impide instalar ISB | 3 | 2 | 6 | Pasos en el documento 11. **Ha ocurrido** y se resolvió |
| R-15 | Alguien entra en la cuenta de GitHub y publica un APK con la firma auténtica | 1 | 3 | 3 | Verificación en dos pasos y revisión de los commits |
| R-13 | La clave de firma de pruebas es pública y permitiría firmar una actualización falsa | 1 | 3 | 3 | Usar solo `isb-release-apk`, firmado con la clave privada (D-12) |

El detalle de las medidas de protección está en [Seguridad](10-seguridad.md).

## Límite conocido

ISB añade fricción, no una barrera absoluta. Quien tenga el móvil puede quitarle permisos o desinstalarla, y las redes siguen disponibles en otros dispositivos.
