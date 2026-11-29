#!/bin/sh
# CodeTrace | Referencia: POSIX sh (WSL/Linux/Git Bash).
# Ejecutar: sh euclides.sh
# Desde la carpeta del ejercicio, en Linux/WSL o Git Bash.

# El algoritmo de Euclides conserva el MCD de los dos operandos positivos.
a=48
b=18
while [ "$b" -ne 0 ]; do
    # El nuevo par es (divisor, resto): el segundo valor disminuye hasta cero.
    resto=$((a % b))
    a=$b
    b=$resto
done
# Cuando b es cero, a es el máximo común divisor.
printf 'MCD: %s\n' "$a"

# Salida esperada:
#   MCD: 6
