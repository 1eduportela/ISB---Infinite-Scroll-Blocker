# 3. Estructura de Desglose del Trabajo (EDT)

| Código | Paquete de trabajo | Entregable | Requisitos | Estado |
|---|---|---|---|---|
| **1** | **Gestión y planificación** | | | |
| 1.1 | Alcance, objetivos y requisitos | Documentos 01 y 02 | - | Hecho |
| 1.2 | EDT, cronograma y riesgos | Documentos 03, 04 y 05 | - | Hecho |
| 1.3 | Diseño técnico y decisiones | Documentos 06 y 08 | - | Hecho |
| 1.4 | Seguridad y lecciones aprendidas | Documentos 10 y 11 | RNF-03, RNF-04 | Continuo |
| 1.5 | Bitácora | `BITACORA.md`, en cada commit | - | Continuo |
| **2** | **Base del proyecto** | | | |
| 2.1 | Proyecto Android en Java con Gradle | App que compila | RNF-01, RNF-02 | Hecho |
| 2.2 | Integración continua | APK de cada commit | RNF-07 | Hecho |
| 2.3 | Pantalla de activación y estado | `MainActivity` | RF-07, RF-09, RF-10, RF-12 | Hecho |
| **3** | **Corte de conexión** | | | |
| 3.1 | Lista de dominios y coincidencia | `BlockList` y sus pruebas | RF-04 | Hecho |
| 3.2 | Análisis y respuesta de paquetes DNS | `DnsPacket` y sus pruebas | RF-04, RF-05 | Hecho |
| 3.3 | Servicio VPN local | `DnsVpnService` | RF-04, RF-05, RF-08 | Hecho |
| 3.4 | Recuperación tras reinicio | `BootReceiver` | RF-03, RF-06 | Hecho |
| **4** | **Bloqueo de apps** | | | |
| 4.1 | Cierre de apps al abrirse | `AppBlockerService` | RF-01 | Hecho |
| 4.2 | Aviso de desinstalación al instalar una red | `AppBlockerService` | RF-02 | Hecho |
| **5** | **Pruebas** | | | |
| 5.1 | Pruebas automáticas en emulador | `scripts/prueba-emulador.sh` | RF-01, RF-04, RF-05 | Hecho |
| 5.2 | Pruebas en móvil real | Informe | Todos | En curso |
| **6** | **Cierre** | | | |
| 6.1 | Firma con clave privada | `isb-release-apk` y documento 09 | RNF-08 | Hecho |
| 6.2 | Manual de uso con capturas | Documento 12 y `scripts/capturas.py` | RF-12 | Hecho |
| 6.3 | Versión 1.0 y cierre | APK e informe final | - | Pendiente |

"Hecho" indica que está programado. La aceptación depende del [plan de pruebas](07-plan-de-pruebas.md).
