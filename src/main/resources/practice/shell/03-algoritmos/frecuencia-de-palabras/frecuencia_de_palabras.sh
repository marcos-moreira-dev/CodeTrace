# CodeTrace | Referencia: POSIX sh (Linux/WSL)
# Ejecutar: sh frecuencia_de_palabras.sh
# Desde la carpeta del ejercicio, en una copia.

#!/bin/sh
# Cliente de procesamiento de texto con tuberías POSIX.
#
# sort agrupa términos iguales y uniq -c cuenta ocurrencias. El shell
# coordina procesos externos: no se reinventan colecciones ni estructuras
# de datos OOP. La complejidad depende de sort, no solo del bucle shell.
set -eu
# Envía una palabra por línea; la clasificación reúne iguales y el conteo reduce cada grupo.
printf '%s\n' manzana pera manzana naranja pera manzana |
    sort |
    uniq -c

# Salida esperada:
#         3 manzana
#         1 naranja
#         2 pera
