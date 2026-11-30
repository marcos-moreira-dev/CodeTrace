# CodeTrace | Referencia: PowerShell 7.4
# Ejecutar: pwsh -NoProfile -File frecuencias_objetos.ps1
# Desde la carpeta del ejercicio, en una copia.

<#
Cliente de frecuencia de valores mediante Group-Object.

Primero se construyen grupos de cadenas; después se selecciona
su nombre y cantidad. El pipeline expresa un proceso de datos
sin implementar un árbol o un comparador artificial en PowerShell.
El costo concreto depende de la implementación de Group-Object.
#>
$palabras = @('red', 'datos', 'red', 'algoritmo', 'datos', 'red')
# Agrupa por valor, ordena los grupos por frecuencia y proyecta las columnas de interés.
$palabras |
    Group-Object |
    Sort-Object Count -Descending |
    Select-Object Name, Count |
    Format-Table -AutoSize

# Salida esperada:
#   Name       Count
#   ----       -----
#   red            3
#   datos          2
#   algoritmo      1
