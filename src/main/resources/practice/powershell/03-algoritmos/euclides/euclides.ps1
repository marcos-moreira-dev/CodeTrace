# CodeTrace | Referencia: PowerShell 7.4.
# Ejecutar: pwsh -File euclides.ps1
# Desde la carpeta del ejercicio.

# Calcula el máximo común divisor de los enteros positivos del ejemplo mediante restos sucesivos.
function Get-Mcd {
    param([int]$A, [int]$B)
    while ($B -ne 0) {
        # La identidad de Euclides conserva el MCD al reemplazar el par por divisor y resto.
        $resto = $A % $B
        $A = $B
        $B = $resto
    }
    # Al anularse el segundo término, el primero es el MCD.
    return $A
}
Write-Host ("MCD: " + (Get-Mcd -A 48 -B 18))

# Salida esperada:
#   MCD: 6
