# 9. Firma de la aplicación

Android solo acepta una actualización si lleva la misma firma que la app instalada. Por eso la clave de publicación debe ser secreta y no se puede perder.

| Clave | Dónde está | Para qué |
|---|---|---|
| Pruebas | `app/debug.keystore`, pública | Emuladores de GitHub Actions. **No instalar en un móvil de uso diario** |
| Publicación | Copia del propietario y secretos de GitHub | APK `isb-release-apk` |

## Crear la clave

Se hace una sola vez, en un ordenador con Java y en una carpeta **fuera del repositorio**:

```
keytool -genkeypair -keystore isb-release.jks -storetype PKCS12 -alias isb -keyalg RSA -keysize 4096 -validity 10000 -dname "CN=ISB"
```

Pedirá una contraseña nueva. Al escribirla no se ve nada en pantalla.

En Windows, si no reconoce `keytool`, está en la carpeta `bin` del JDK o en `C:\Program Files\Android\Android Studio\jbr\bin`.

## Copiarla como texto

Cada orden deja la clave en el portapapeles, salvo en Linux, que la muestra en pantalla.

- Windows (PowerShell): `[Convert]::ToBase64String([IO.File]::ReadAllBytes("$PWD\isb-release.jks")) | Set-Clipboard`
- Mac: `base64 -i isb-release.jks | pbcopy`
- Linux: `base64 -w0 isb-release.jks`

## Guardarla en GitHub

En el repositorio: **Settings > Secrets and variables > Actions > New repository secret**. Se crean dos:

| Nombre | Contenido |
|---|---|
| `ISB_KEYSTORE_BASE64` | El texto copiado en el paso anterior |
| `ISB_KEYSTORE_PASSWORD` | La contraseña elegida |

Después, en **Actions > Android > Run workflow**, se genera el APK firmado.

## Copia de seguridad

Guarda `isb-release.jks` y su contraseña en un gestor de contraseñas o en dos sitios distintos. GitHub no permite recuperar un secreto. Sin la clave, solo se podrá actualizar desinstalando ISB primero.

No se envían por chat ni por correo, y no se suben al repositorio.

## Comprobar un APK

El paso "Huella de la firma" de GitHub Actions muestra el SHA-256 del certificado. Debe ser siempre el mismo en todas las versiones.
