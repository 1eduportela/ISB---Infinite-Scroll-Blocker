# 6. Arquitectura

## Componentes

```mermaid
flowchart TD
    UI[MainActivity<br>activación y estado] --> VPN[DnsVpnService<br>filtro DNS]
    BR[BootReceiver<br>reinicio y actualización] --> VPN
    UI -.abre Ajustes.-> ACC[AppBlockerService<br>cierre de apps]
    VPN --> DNS[DnsPacket]
    VPN --> BL[BlockList]
    ACC --> BL
```

| Componente | Responsabilidad |
|---|---|
| `BlockList` | Única fuente de apps y dominios bloqueados |
| `DnsPacket` | Lee consultas DNS y construye respuestas |
| `DnsVpnService` | Recibe las consultas y decide si las bloquea o las reenvía |
| `AppBlockerService` | Cierra las redes al abrirse y propone desinstalarlas al instalarse |
| `BootReceiver` | Recupera el filtro al reiniciar o actualizar |
| `MainActivity` | Pide los permisos y muestra el estado |

`BlockList` y `DnsPacket` no dependen de Android, así que se prueban sin emulador.

## Flujo de una consulta DNS

1. La VPN anuncia una dirección DNS propia y solo encamina el tráfico hacia ella.
2. El móvil envía ahí la consulta.
3. Si el dominio está bloqueado, ISB responde `NXDOMAIN` (no existe).
4. Si no lo está, ISB se la devuelve a Android (`DnsResolver`), que la resuelve en la red real y la cifra si esa red lo admite. En Android 8 y 9 no existe esa función, así que ISB pregunta directamente al DNS de la red, sin cifrar.
5. El resto del tráfico no pasa por ISB.

## Notas de diseño

- **IPv6:** Android corta la familia IP que la VPN no menciona. Se permite de forma explícita con `allowFamily`.
- **ISB fuera de su propia VPN:** se excluye con `addDisallowedApplication` para llegar al DNS real de la red.
- **"Bloquear conexiones sin VPN" debe quedar desactivado:** esa opción de Ajustes cortaría internet, porque ISB solo encamina el DNS. "VPN siempre activada" sí se puede usar.
- **DNS privado:** en modo automático, Android habla sin cifrar con ISB, pero ese tramo no sale del móvil. Si se elige un proveedor a mano, evita el filtro, y la pantalla lo avisa.
- **DNS cifrado del navegador:** se bloquean los proveedores más comunes y se responde a Firefox con su señal para no activarlo solo.
- **Detección de instalaciones:** desde Android 8, `PACKAGE_ADDED` no llega a receptores del manifiesto. Lo registra `AppBlockerService` mientras está activo.
- **Accesibilidad mínima:** solo recibe avisos de las apps de `BlockList` y tiene desactivada la lectura de pantalla (`canRetrieveWindowContent="false"`).

## Privacidad

Las consultas se tratan en memoria y no se guardan ni se registran. Las permitidas llegan al mismo DNS que usaría el móvil sin ISB.
