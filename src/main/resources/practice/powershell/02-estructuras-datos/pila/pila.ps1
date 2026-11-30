# CodeTrace | Referencia: PowerShell 7.4.
# Ejecutar: pwsh -NoProfile -File pila.ps1
# Desde la carpeta del ejercicio, en una copia.

# Utiliza una pila genérica con disciplina LIFO; la cima es el último elemento insertado.
$pila = [System.Collections.Generic.Stack[int]]::new()
$pila.Push(12)
$pila.Push(8)
# Extrae el último valor apilado y presenta el resultado.
Write-Host ("Desapilado: " + $pila.Pop())

# Salida esperada:
#   Desapilado: 8
