# 11. Lecciones aprendidas

## Producto

- **Sencillez y bloqueo imposible de quitar no van juntos.** Impedir que se desactive exige Device Owner: un ordenador y un móvil sin cuentas. Se eligió la sencillez (D-02).
- **Restablecer el móvil no es obligatorio para Device Owner.** Puede bastar con quitar todas las cuentas y usuarios adicionales, aunque depende de la marca. Queda anotado por si se retoma.
- **Una app normal no puede impedir descargas de Play Store.** Solo puede reaccionar cuando la app ya está instalada.
- **Un solo permiso ya aporta valor.** La VPN corta la conexión con un toque. La accesibilidad es una segunda capa, porque Android la dificulta.

## Instalación en Android 15

| Situación | Causa probable | Qué hacer |
|---|---|---|
| El enlace abre la app de GitHub | Android asocia los enlaces a la app | Copiarlo y pegarlo en Chrome |
| No aparece un botón de descarga | Se descarga tocando el nombre, con la sesión iniciada en el navegador | Iniciar sesión en github.com en Chrome |
| Google bloquea la instalación | Play Protect desconfía de una app externa que pide accesibilidad | Más detalles > Instalar de todas formas |
| Accesibilidad no se deja activar | Restricción de Android a apps de fuera de Play Store. En Android 15 el aviso dice "Se ha denegado el acceso a la aplicación" | Ver el procedimiento siguiente |
| No deja instalar encima | La firma es distinta a la de la versión instalada | Desinstalar primero. Solo debe pasar al cambiar de la clave de pruebas a la privada |

**Permitir el ajuste restringido.** El orden importa, porque la opción no aparece hasta que se intenta una vez:

1. En Accesibilidad, intentar activar ISB y cerrar el aviso.
2. Ir a Ajustes > Aplicaciones > ISB > menú ⋮ > **Permitir ajustes restringidos**.
3. Volver a Accesibilidad y activarla.

Al desinstalar ISB se pierde este permiso y hay que repetirlo. Al actualizar encima, no debería hacer falta.

## Técnica

- **La VPN debe permitir IPv6 de forma explícita**, o Android corta ese tráfico.
- **Comparar dominios completos, no texto.** Buscar `x.com` como texto bloquearía `netflix.com`.
- **No hacía falta un DNS externo.** Desde Android 10, `DnsResolver` permite devolver la consulta al sistema, que conserva su cifrado. La idea fue del propietario (D-11).
- **Lint no reconoce las VPN** al validar `systemExempted`, aunque Android sí las admite.
- **Un emulador en cada commit** permite detectar fallos sin depender del móvil, pero no sustituye al móvil real: no reproduce Play Protect, los ajustes restringidos ni los cambios de cada marca.

- **Leer la pantalla con `uiautomator` pausa la accesibilidad.** Durante las capturas, ISB parecía inactiva en el texto y activa en la imagen. No era un fallo de la app.

## Firma y publicación

- **La clave privada debe existir antes de la primera instalación de uso diario.** Cambiarla después obligó a desinstalar.
- **Una clave de pruebas compartida es cómoda y arriesgada.** Sirve para los emuladores, no para un móvil personal.
- **Descargar desde Actions es incómodo en el móvil.** Releases daría un enlace directo, sin ZIP ni inicio de sesión. Está pendiente de decidir (D-13).
