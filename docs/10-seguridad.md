# 10. Seguridad

## En resumen

ISB está diseñada para hacer poco y poder comprobarse: no tiene servidores, no recoge datos, no abre accesos desde fuera y pide los permisos justos para bloquear cuatro redes. Eso reduce mucho el riesgo, pero no lo elimina. **No ha pasado una auditoría independiente**, y sus límites se detallan más abajo.

## Por qué es segura

| Medida | Qué evita | Dónde comprobarlo |
|---|---|---|
| La VPN es local y solo recibe consultas DNS | Que ISB vea contraseñas, mensajes o el contenido de las webs | `addRoute` en `DnsVpnService` |
| Las consultas permitidas vuelven a Android (Android 10 o superior) | Depender de un proveedor externo o perder el cifrado que Android usaría | `forwardToAndroid` en `DnsVpnService` |
| No guarda ni registra los dominios consultados | Que quede un historial de navegación | Mensajes `Log` del código, sin dominios |
| No puede leer la pantalla | Espiar lo que se ve o se escribe | `canRetrieveWindowContent="false"` en `app_blocker.xml` |
| Solo recibe avisos de las cuatro redes | Saber qué otras apps se usan | `packageNames` en `AppBlockerService` |
| Sin servidores, cuentas, publicidad ni analítica | Que los datos salgan hacia terceros | Sin dependencias en la app; ver `app/build.gradle` |
| Sus servicios no son accesibles para otras apps | Que otra app la controle | `exported="false"` en el manifiesto |
| Datos excluidos de las copias de seguridad | Extraer información por esa vía | `allowBackup="false"` |
| APK de publicación firmado con clave privada y sin modo de desarrollo | Actualizaciones falsas y manipulación por USB | [Firma](09-firma.md) |
| La clave solo la usa un trabajo separado, sin acciones de terceros | Que un componente externo robe la clave | Trabajo `release` en `android.yml` |
| Código público | Tener que fiarse de la palabra del autor | Este repositorio |

## Qué pasa al abrir la app del banco

1. La app pregunta la dirección de `mibanco.es`. La consulta pasa un instante por ISB, dentro del móvil.
2. ISB ve que no es una red bloqueada y se la devuelve a Android, que la resuelve y la cifra si la red lo admite.
3. La app se conecta al banco directamente. Esa conexión, con la contraseña y los datos, va cifrada y **no pasa por ISB**.

Si la consulta es de `instagram.com`, ISB responde que no existe y no sale del móvil.

## Permisos

| Permiso | Para qué |
|---|---|
| VPN (se acepta en pantalla) | Recibir las consultas DNS |
| Accesibilidad (se activa en Ajustes) | Detectar que se abre una de las cuatro redes y volver al inicio |
| `INTERNET`, `ACCESS_NETWORK_STATE` | Resolver las consultas permitidas en la red actual |
| `FOREGROUND_SERVICE`, `FOREGROUND_SERVICE_SYSTEM_EXEMPTED` | Mantener el filtro activo |
| `RECEIVE_BOOT_COMPLETED` | Recuperarlo al reiniciar |
| `REQUEST_DELETE_PACKAGES` | Proponer la desinstalación. Android siempre pide confirmación |

ISB no pide contactos, ubicación, cámara, micrófono, archivos ni SMS.

## Límites y riesgos que quedan

- **Accesibilidad es un permiso potente.** ISB lo usa al mínimo, pero una versión falsa podría abusar de él. Por eso importa instalar solo el APK firmado.
- **El DNS puede ir sin cifrar.** Si la red no admite cifrado, quien la gestione puede ver qué dominios se visitan, no su contenido. Es lo mismo que ocurre sin ISB. En Android 8 y 9 sale siempre sin cifrar.
- **Los proveedores comunes de DNS cifrado están bloqueados** para que no eviten el filtro. Un navegador configurado con uno de ellos dejará de usarlo.
- **La cuenta de GitHub es crítica.** Quien entrara en ella podría cambiar el código y publicar un APK con la firma auténtica.
- **La clave de pruebas es pública.** Un APK firmado con ella no debe usarse a diario.
- **No es un antivirus** ni protege de webs o apps maliciosas.
- **El bloqueo se puede quitar desde Ajustes.** Es una limitación de eficacia, no una vía de entrada al móvil.

## Recomendaciones de uso

1. Instalar solo `isb-release-apk`, descargado de este repositorio.
2. Activar la verificación en dos pasos en GitHub y en Google.
3. Mantener Play Protect activado. Si hay que pausarlo para instalar, reactivarlo al terminar.
4. Retirar después el permiso de instalar aplicaciones desconocidas al navegador y al gestor de archivos.
5. Dejar desactivada la depuración USB si no se usa.
6. Mantener Android actualizado.
7. Si un navegador avisa de un certificado no válido, no continuar.

## Verificar la firma

La huella SHA-256 del certificado de publicación es:

```
30ccb1b2dc9872db9b0f9103aa00e029669baca39d89487fe7d93ba6ad70e55f
```

Se puede comprobar con `apksigner verify --print-certs app-release.apk`. Si no coincide, no hay que instalar el APK. La huella es pública y no permite firmar nada.

## Avisar de un fallo

Si el fallo puede poner en riesgo a alguien, no conviene publicar los detalles en una incidencia abierta. Hay que contactar antes con el propietario, @1eduportela.
