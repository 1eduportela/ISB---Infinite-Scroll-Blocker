# Bitácora

Una entrada por commit, de la más reciente a la más antigua.

## 009 - 2026-12-26 - Manual de uso con capturas

**Fase:** 6, cierre (EDT 6.2)

**Hecho**

- Manual de uso con capturas reales de Android 15 en español.
- Apartado de problemas con los permisos y registro para anotar los que surjan.
- Las capturas se regeneran a mano desde Actions con "Capturas del manual".

**Pruebas:** en el emulador con API 35 se han recorrido la activación completa, incluida la denegación de accesibilidad y su solución, y el aviso del DNS privado. Las imágenes confirman que YouTube se abre y se cierra.

**Pendiente**

- La ayuda de la app habla de "ajuste restringido", pero Android 15 muestra "Se ha denegado el acceso a la aplicación". Conviene corregir el texto en la próxima versión.
- El mensaje "Bloqueado por ISB" no se ve en las capturas al cerrar una app. Hay que comprobarlo en el móvil real.
- Anotar el modelo del móvil del propietario.

## 008 - 2026-12-22 - Bloqueo confirmado en el móvil real

**Fase:** 5, pruebas

**Hecho**

- El propietario confirma que ISB funciona en su móvil con Android 15.
- Cerrada la incidencia de accesibilidad de la entrada 007.
- Actualizados el plan de pruebas y el cronograma.

**Pruebas:** superadas PR-01 y PR-07; PR-05 y PR-06, a falta de detalle. Las demás siguen pendientes.

**Siguiente paso:** 24 horas de uso normal (PR-12) y el resto de casos antes de la versión 1.0.

## 007 - 2026-12-22 - Seguridad y lecciones aprendidas

**Fase:** 1, gestión, y 5, pruebas

**Hecho**

- Nuevo documento de seguridad: medidas, permisos, límites y huella de la firma. Resumen en el README.
- Nuevo documento de lecciones aprendidas, con los problemas de instalación en Android 15 y su solución.
- El propietario creó la clave privada y GitHub generó el primer `isb-release-apk` (0.4.0) con ella.
- Actualizados el plan de pruebas, los riesgos, la EDT y el cronograma.

**Pruebas:** la 0.4.0 supera las pruebas automáticas en Android 8, 11 y 15. En el móvil real faltan resultados.

**Incidencia abierta:** accesibilidad no se deja activar en el móvil del propietario tras la reinstalación. Causa probable: ajuste restringido de Android.

**Pendiente de decidir:** publicar los APK en Releases (D-13).

**Siguiente paso:** resolver la incidencia y completar las pruebas en el móvil real.

## 006 - 2026-12-22 - Preparación de la firma privada

**Fase:** 6, cierre (EDT 6.1)

**Hecho**

- GitHub Actions firma `isb-release-apk` con la clave privada del propietario, guardada como secreto (D-12). Si no existe, omite ese paso.
- Esa versión no es de desarrollo y se rechaza si lleva la firma pública de pruebas.
- Instrucciones en `docs/09-firma.md`.

**Pruebas:** la firma se comprueba en cada commit con una clave desechable. El resultado está en la pestaña Actions.

**Siguiente paso:** el propietario crea la clave, desinstala la versión de pruebas e instala `isb-release-apk`.

## 005 - 2026-12-22 - Las consultas permitidas vuelven a Android

**Fase:** 3, corte de conexión

**Hecho**

- ISB ya no envía por su cuenta las consultas permitidas. Se las devuelve a Android, que decide si las cifra (D-11, idea del propietario). Requiere Android 10; en Android 8 y 9 sigue como antes.
- El propietario ha instalado la versión 0.2.0 en su móvil con Android 15. Play Protect o el fabricante bloqueó la instalación al principio.
- Añadidos los riesgos R-12 y R-13.

**Pruebas:** el resultado de los emuladores está en la pestaña Actions. Falta comprobar el cifrado en una red que lo admita (PR-13).

**Siguiente paso:** clave de firma privada y pruebas en el móvil real.

## 004 - 2026-12-22 - Corrección de la compilación

**Fase:** 5, pruebas

**Hecho**

- El análisis de código rechazaba el tipo de servicio de la VPN. Android lo admite en apps de VPN autorizadas, así que se marca como excepción en el manifiesto.
- README y arquitectura adaptados al alcance sin Device Owner, que faltaban en la entrada 003.

**Pruebas:** la compilación de la entrada 003 falló y no generó APK. El resultado de esta está en la pestaña Actions.

**Siguiente paso:** probar en el móvil real (EDT 5.2).

## 003 - 2026-12-22 - Primer bloqueo funcional

**Fase:** 3, corte de conexión, y 4, bloqueo de apps

**Cambio de alcance:** se descarta Device Owner (D-02). El propietario prefiere instalar y que funcione, aunque el bloqueo se pueda quitar desde Ajustes.

**Hecho**

- VPN local que corta los dominios de X, Instagram, TikTok y YouTube.
- Cierre de las cuatro apps al abrirse y aviso para desinstalarlas si se instalan.
- Recuperación automática al reiniciar el móvil.
- Pantalla con los dos pasos de activación.
- Prueba automática en emuladores con Android 8, 11 y 15.
- Documentación adaptada al nuevo alcance.

**Pruebas:** 7 pruebas unitarias superadas. El resultado de los emuladores está en la pestaña Actions.

**Siguiente paso:** probar en el móvil real (EDT 5.2).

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
