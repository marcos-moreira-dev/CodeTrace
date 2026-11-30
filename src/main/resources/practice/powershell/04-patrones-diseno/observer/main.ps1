# CodeTrace | Referencia: PowerShell 7+, callbacks en dos archivos
# Ejecutar: pwsh -NoProfile -File main.ps1
# Desde la carpeta del ejercicio, en una copia.
# Carga las operaciones del sujeto observable; el cliente no implementa la distribución de eventos.
. "$PSScriptRoot/Eventos.ps1"
# Conecta la reacción de presentación al publicador.
Registrar-Observador -Handler {
    param([string]$evento)
    Write-Host "Evento: $evento"
}
# Emite un hecho para que los suscriptores reaccionen sin acoplar el emisor a la consola.
Publicar-Evento -Evento "Factura 001"

# Salida esperada:
#   Evento: Factura 001
