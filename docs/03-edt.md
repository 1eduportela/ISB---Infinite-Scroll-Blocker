# 3. Estructura de Desglose del Trabajo (EDT)

| Código | Paquete de trabajo | Entregable | Requisitos |
|---|---|---|---|
| **1** | **Gestión y planificación** | | |
| 1.1 | Alcance, objetivos y requisitos | Documentos 01 y 02 | - |
| 1.2 | EDT, cronograma y riesgos | Documentos 03, 04 y 05 | - |
| 1.3 | Diseño técnico y decisiones | Documentos 06 y 08 | - |
| 1.4 | Bitácora | `BITACORA.md`, en cada commit | - |
| **2** | **Base del proyecto** | | |
| 2.1 | Proyecto Android en Java con Gradle | App vacía que compila | RNF-01, RNF-02 |
| 2.2 | Integración continua | APK de cada commit en GitHub Actions | RNF-07 |
| 2.3 | Pantalla de estado | Estado de cada capa | RF-09, RF-10, RF-12 |
| **3** | **Bloqueo de apps** | | |
| 3.1 | Receptor de administración y activación por ADB | ISB como Device Owner | RF-12 |
| 3.2 | Ocultar apps de la lista | Redes ocultas | RF-01 |
| 3.3 | Detectar instalaciones y revisar periódicamente | Reinstalación bloqueada | RF-02, RF-03 |
| 3.4 | Desinstalación limpia | Botón "Desinstalar" | RF-11 |
| **4** | **Bloqueo web** | | |
| 4.1 | Lista de dominios y coincidencia | Filtro con pruebas unitarias | RF-04 |
| 4.2 | Análisis y respuesta de paquetes DNS | Analizador con pruebas unitarias | RF-04, RF-05 |
| 4.3 | Servicio VPN local | Webs bloqueadas | RF-04, RF-05 |
| 4.4 | Políticas de Chrome | Chrome sin DNS seguro | RF-08 |
| **5** | **Protección** | | |
| 5.1 | VPN siempre activa y bloqueo de ajustes de red | Filtro no desactivable | RF-06, RF-07 |
| 5.2 | Modo seguro y usuarios secundarios | Restricciones activas | RF-13 |
| 5.3 | Recuperación tras reinicio | Servicio persistente | RF-03, RNF-06 |
| **6** | **Pruebas y cierre** | | |
| 6.1 | Pruebas en emulador | Informe | Todos |
| 6.2 | Pruebas en móvil real | Informe | Todos |
| 6.3 | Firma y versión 1.0 | APK firmado | RNF-08 |
| 6.4 | Manual de usuario y cierre | Manual e informe final | - |

La desinstalación limpia (3.4) se hace antes que la protección (5) para no dejar bloqueado el móvil de pruebas.
