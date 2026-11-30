# CodeTrace | Referencia: PowerShell 7+, callbacks en dos archivos
# Ejecutar: pwsh -NoProfile -File main.ps1
# Desde la carpeta del ejercicio, en una copia.
# Conserva las suscripciones en el ámbito del script que actúa como publicador.
$script:Handlers = @()
# Registra una reacción para futuras publicaciones.
function Registrar-Observador {
    param([scriptblock]$Handler)
    $script:Handlers += $Handler
}
# Distribuye el evento sincrónicamente a todos los observadores registrados.
function Publicar-Evento {
    param([string]$Evento)
    foreach ($handler in $script:Handlers) { & $handler $Evento }
}

# Salida esperada:
#   Evento: Factura 001
