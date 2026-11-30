# CodeTrace | Referencia: PowerShell 7.4
# Ejecutar: pwsh -NoProfile -File cola_generica.ps1
# Desde la carpeta del ejercicio, en una copia.

<#
Cliente de una cola FIFO .NET desde PowerShell 7.4.

System.Collections.Generic.Queue[T] permite Enqueue/Dequeue y elimina
la necesidad de desplazar arreglos manualmente. Estas operaciones son
O(1) amortizado. Se conserva el pipeline para presentar resultados.
#>
# Utiliza una cola genérica para conservar el orden de llegada de los trabajos.
$cola = [System.Collections.Generic.Queue[string]]::new()
$cola.Enqueue('factura')
$cola.Enqueue('correo')
$cola.Enqueue('respaldo')
# Consume el trabajo más antiguo hasta vaciar el contenedor.
while ($cola.Count -gt 0) {
    [pscustomobject]@{ Trabajo = $cola.Dequeue() }
}

# Salida esperada:
#   Trabajo
#   -------
#   factura
#   correo
#   respaldo
