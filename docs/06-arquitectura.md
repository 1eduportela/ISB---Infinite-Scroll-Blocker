# 6. Arquitectura

Diseño previsto. Se ajustará con lo que se aprenda en las pruebas.

## Componentes

```mermaid
flowchart TD
    UI[MainActivity<br>estado y desinstalar] --> PM[PolicyManager]
    AR[AdminReceiver<br>Device Owner] --> PM
    BR[BootReceiver] --> PM
    JOB[ReviewJob<br>revisión periódica] --> PM
    VPN[DnsVpnService] --> PKG[PackageWatcher<br>instalaciones]
    PKG --> PM
    PM --> BL[BlockList]
    VPN --> DF[DomainFilter]
    VPN --> DNS[DnsPacket]
    DF --> BL
    PM --> DPM[DevicePolicyManager de Android]
```

| Componente | Responsabilidad |
|---|---|
| `BlockList` | Única fuente de paquetes y dominios bloqueados |
| `AdminReceiver` | Recibe la activación como Device Owner |
| `PolicyManager` | Aplica y retira todas las políticas |
| `PackageWatcher` | Detecta apps instaladas mientras el servicio está vivo |
| `ReviewJob` | Revisa cada 15 minutos por si se perdió un aviso |
| `BootReceiver` | Aplica las políticas al arrancar |
| `DnsVpnService` | Recibe las consultas DNS y decide si las responde o las reenvía |
| `DnsPacket` | Lee consultas y construye respuestas DNS |
| `DomainFilter` | Decide si un dominio está bloqueado |
| `MainActivity` | Muestra el estado e inicia la desinstalación |

`BlockList`, `DnsPacket` y `DomainFilter` no dependen de Android, así que se prueban sin emulador.

## Flujo de una consulta DNS

1. La VPN anuncia una dirección DNS propia y solo encamina el tráfico hacia ella.
2. El móvil envía ahí la consulta.
3. Si el dominio está bloqueado, ISB responde `NXDOMAIN` (no existe).
4. Si no lo está, ISB la reenvía al DNS de la red y devuelve la respuesta.
5. El resto del tráfico no pasa por ISB.

## Notas de diseño

- **Detección de instalaciones:** desde Android 8, `PACKAGE_ADDED` no llega a receptores declarados en el manifiesto. Se registra en tiempo de ejecución desde el servicio, y `ReviewJob` cubre los huecos.
- **VPN siempre activa sin modo estricto:** el modo que bloquea conexiones fuera de la VPN cortaría internet, porque ISB solo encamina el DNS. Por eso se fija con `lockdownEnabled = false`.
- **DNS privado:** se fija el modo automático y se impide cambiarlo con `DISALLOW_CONFIG_PRIVATE_DNS`. Ambas opciones existen desde Android 10. Android 8 no tiene este ajuste y en Android 9 no se puede fijar (R-11).
- **Restablecimiento de fábrica:** no se restringe.

## Activación

```
adb shell dpm set-device-owner com.eduportela.isb/.AdminReceiver
```

## Desinstalación

1. Pedir confirmación.
2. Mostrar de nuevo las apps ocultas.
3. Retirar restricciones, políticas de Chrome y VPN siempre activa.
4. Liberar el Device Owner.
5. Abrir la desinstalación de Android.

Si se cancela el último paso, el bloqueo ya no está activo. La pantalla de estado lo indicará y solo ofrecerá terminar de desinstalar.

## Privacidad

Las consultas se tratan en memoria y no se guardan. Las permitidas llegan al mismo DNS que usaría el móvil sin ISB.
