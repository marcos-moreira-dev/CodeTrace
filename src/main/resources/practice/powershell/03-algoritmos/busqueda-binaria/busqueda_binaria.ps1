# CodeTrace | Referencia: PowerShell 7.4
# Ejecutar: pwsh -File busqueda_binaria.ps1
# Desde la carpeta del ejercicio.

<#
Cliente de búsqueda binaria en una secuencia numérica ordenada.

El algoritmo conserva un intervalo semiabierto de candidatos.
Cada comparación descarta media región, por lo que su costo es
O(log n) tiempo y O(1) espacio. No confundir este algoritmo
con Where-Object, cuyo filtrado secuencial cuesta O(n).
#>
# Busca en una secuencia ordenada y devuelve el índice o -1 si no existe.
function Find-Binary {
    param([int[]] $Datos, [int] $Objetivo)
    $inicio = 0
    $fin = $Datos.Count
    # Mantiene el intervalo semiabierto de candidatos; al quedar vacío, termina.
    while ($inicio -lt $fin) {
        $mitad = $inicio + [int][math]::Floor(($fin - $inicio) / 2)
        if ($Datos[$mitad] -eq $Objetivo) { return $mitad }
        # El orden de los datos permite descartar una mitad sin examinar sus elementos.
        if ($Datos[$mitad] -lt $Objetivo) { $inicio = $mitad + 1 }
        else { $fin = $mitad }
    }
    return -1
}
Find-Binary -Datos @(2, 5, 8, 12, 21) -Objetivo 12

# Salida esperada:
#   3
