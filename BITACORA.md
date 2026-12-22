# Bitácora

Una entrada por commit, de la más reciente a la más antigua.

## 002 - 2026-12-22 - Base del proyecto Android

**Fase:** 2, base del proyecto (EDT 2.1 y 2.2, y primera parte de 2.3)

**Hecho**

- Proyecto Android en Java con pantalla de estado.
- GitHub Actions compila, analiza el código y guarda el APK en cada commit.
- Clave de pruebas incluida en el repositorio, para poder actualizar entre APK de desarrollo.
- Compatibilidad ampliada a Android 8 o superior (D-06).
- YouTube Music puede dejar de funcionar (D-07, confirmada).

**Pruebas:** el resultado de la compilación está en la pestaña Actions. Falta instalar el APK en un móvil real.

**Pendiente de confirmar:** Device Owner obligatorio, o dos modos (D-02).

**Siguiente paso:** bloqueo de apps (EDT 3).

## 001 - 2026-12-22 - Documentación inicial

**Fase:** 1, planificación

**Hecho**

- Alcance, objetivos, requisitos, EDT, cronograma, riesgos, arquitectura y plan de pruebas.
- Registro de decisiones, con Java y las cuatro redes bloqueadas ya confirmadas.

**Pruebas:** ninguna, porque aún no hay código.

**Pendiente de confirmar**

- Uso de Device Owner, con el restablecimiento del móvil que suele implicar (D-02).
- Versión de Android y modelo del móvil (D-06).
- Si YouTube Music puede dejar de funcionar (D-07).

**Siguiente paso:** crear el proyecto Android y la compilación automática en GitHub Actions (EDT 2).
