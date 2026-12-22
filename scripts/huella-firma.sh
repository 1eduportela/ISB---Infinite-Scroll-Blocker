#!/usr/bin/env bash
# Verifica la firma de un APK, rechaza la clave pública de pruebas y muestra la huella.
set -euo pipefail
apksigner=$(ls "$ANDROID_HOME"/build-tools/*/apksigner | sort -V | tail -1)
certificados=$("$apksigner" verify --print-certs "$1")
echo "$certificados" | grep -E "certificate (DN|SHA-256)"
if echo "$certificados" | grep -q "CN=ISB Debug"; then
    echo "ERROR: el APK está firmado con la clave pública de pruebas" >&2
    exit 1
fi
