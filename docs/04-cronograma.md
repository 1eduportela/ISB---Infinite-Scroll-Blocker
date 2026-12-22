# 4. Cronograma e hitos

El ritmo lo marcan las revisiones y las pruebas en el móvil, por lo que se planifica por hitos y no por fechas cerradas. Inicio: 2026-12-22.

| Hito | Fase EDT | Depende de | Criterio de salida | Estado |
|---|---|---|---|---|
| H1 Planificación aprobada | 1 | - | Decisiones D-02, D-06 y D-07 confirmadas | En curso |
| H2 Primer APK | 2 | H1 | GitHub Actions genera un APK que abre | Pendiente |
| H3 Apps bloqueadas | 3 | H2 | Pasan PR-01 a PR-04 | Pendiente |
| H4 Webs bloqueadas | 4 | H2 | Pasan PR-05 y PR-06 | Pendiente |
| H5 Bloqueo protegido | 5 | H3, H4 | Pasan PR-07 a PR-10 | Pendiente |
| H6 Versión 1.0 | 6 | H5 | Plan de pruebas completo en un móvil real | Pendiente |

```mermaid
flowchart LR
    H1[H1 Planificación] --> H2[H2 Primer APK]
    H2 --> H3[H3 Apps]
    H2 --> H4[H4 Webs]
    H3 --> H5[H5 Protección]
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
