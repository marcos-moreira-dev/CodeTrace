# CodeTrace | Referencia: POSIX sh (Linux/WSL)
# Ejecutar: sh seleccion_registros.sh
# Desde la carpeta del ejercicio, en una copia.

#!/bin/sh
# Cliente de procesamiento secuencial de registros.
#
# awk filtra filas y sort ordena la salida por valor numérico.
# POSIX sh actúa como coordinador de procesos en vez de implementar
# tablas hash u ordenamientos en un lenguaje poco adecuado para ello.
set -eu
# Genera filas de nombre y valor; el filtro descarta valores menores a veinte antes de ordenar.
printf '%s\n' 'Ana 20' 'Luis 10' 'Eva 30' 'Ana 25' |
    awk '$2 >= 20 { print $2, $1 }' |
    sort -n

# Salida esperada:
#   20 Ana
#   25 Ana
#   30 Eva
