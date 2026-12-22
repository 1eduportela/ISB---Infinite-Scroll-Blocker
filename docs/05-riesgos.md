# 5. Riesgos

Probabilidad (P) e impacto (I): 1 bajo, 2 medio, 3 alto. Nivel = P x I.

| ID | Riesgo | P | I | Nivel | Respuesta |
|---|---|---|---|---|---|
| R-01 | Pérdida de datos al restablecer el móvil para activar Device Owner | 2 | 3 | 6 | Copia de seguridad previa y pruebas en un móvil secundario |
| R-02 | Un navegador usa DNS cifrado propio y evita el filtro | 3 | 2 | 6 | Políticas de Chrome, bloqueo de proveedores conocidos de DNS cifrado y prueba por navegador |
| R-03 | El fabricante cierra el servicio en segundo plano | 2 | 3 | 6 | VPN siempre activa fijada por política y revisión periódica |
| R-04 | El móvil queda bloqueado por un fallo de ISB | 1 | 3 | 3 | Desinstalación limpia antes que la protección; restablecimiento de fábrica permitido |
| R-05 | Un fallo del filtro deja el móvil sin internet | 2 | 3 | 6 | Pruebas unitarias del analizador DNS y paso libre del tráfico que no es DNS |
| R-06 | Las redes cambian de dominio o de paquete | 2 | 2 | 4 | Lista en un único archivo y actualización del APK |
| R-07 | Se accede mediante clientes alternativos o webs intermediarias | 2 | 2 | 4 | Limitación documentada; ampliar la lista si ocurre |
| R-08 | Se bloquean servicios ajenos por dominios compartidos | 2 | 2 | 4 | Coincidencia por dominio completo y prueba PR-06 |
| R-09 | Se pierde la clave de firma y no se puede actualizar | 1 | 3 | 3 | Copia segura en manos del propietario |
| R-10 | Una versión nueva de Android cambia estas políticas | 1 | 3 | 3 | Repetir el plan de pruebas antes de actualizar |
| R-11 | En Android 8 y 9 no se puede impedir por política que se cambie el DNS privado (existe desde Android 9) | 2 | 2 | 4 | Limitación documentada; prueba específica en Android 9 |

## Límite conocido

ISB añade una barrera fuerte, no absoluta. Quien tenga el móvil puede desinstalarla o restablecerlo, y las redes siguen disponibles en otros dispositivos.
