# CodeTrace | Referencia: PowerShell 7.4.
# Ejecutar: pwsh -NoProfile -File callback.ps1
# Desde la carpeta del ejercicio, en una copia.

# Recibe el dato y una reacción intercambiable, sin conocer el comportamiento concreto del consumidor.
function Invoke-Cambio {
    param([int]$Valor, [scriptblock]$Escucha)
    & $Escucha $Valor
}
# Define la reacción que el cliente entrega a la operación.
$observador = { param($Nuevo) Write-Host ("Cambio: " + $Nuevo) }
Invoke-Cambio -Valor 42 -Escucha $observador

# Salida esperada:
#   Cambio: 42
