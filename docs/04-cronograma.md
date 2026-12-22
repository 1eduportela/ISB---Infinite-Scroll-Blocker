# 4. Cronograma e hitos

El ritmo lo marcan las revisiones y las pruebas en el móvil, por lo que se planifica por hitos y no por fechas cerradas. Inicio: 2026-12-22.

| Hito | Fase EDT | Depende de | Criterio de salida | Estado |
|---|---|---|---|---|
| H1 Planificación aprobada | 1 | - | Decisión D-02 confirmada | Hecho |
| H2 Primer APK | 2 | - | GitHub Actions genera un APK | Hecho |
| H3 Conexión cortada | 3 | H2 | Pasan PR-05 y PR-06 en emulador | Hecho en lo automatizado: dominios bloqueados y permitidos |
| H4 Apps bloqueadas | 4 | H2 | Pasa PR-01 en emulador | Hecho: confirmado en el móvil real |
| H5 Validación en móvil | 5 | H3, H4 | Plan de pruebas completo en el móvil real | En curso: bloqueo confirmado, faltan casos |
| H6 Versión 1.0 | 6 | H5 | APK firmado y manual | Pendiente |

```mermaid
flowchart LR
    H1[H1 Planificación] --> H3[H3 Conexión]
    H2[H2 Primer APK] --> H3
    H2 --> H4[H4 Apps]
    H3 --> H5[H5 Móvil real]
    H4 --> H5
    H5 --> H6[H6 Versión 1.0]
```

## Responsabilidades

| Tarea | Propietario (@1eduportela) | Claude |
|---|---|---|
| Decisiones y aprobación de hitos | Responsable | Propone |
| Código y documentación | Revisa | Responsable |
| Pruebas unitarias y compilación | Informado | Responsable |
| Pruebas en móvil real | Responsable | Prepara los pasos y corrige |
| Custodia de la clave de firma | Responsable | Sin acceso |
