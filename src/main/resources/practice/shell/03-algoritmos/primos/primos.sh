#!/bin/sh
# CodeTrace | Referencia: POSIX sh (WSL/Linux/Git Bash).
# Ejecutar: sh primos.sh
# Desde la carpeta del ejercicio, en Linux/WSL o Git Bash.

# Demuestra la prueba de primalidad por división de un entero mayor que uno.
numero=17
divisor=2
primo=1
# Busca un divisor propio entre 2 y n-1; el peor caso requiere O(n) pruebas.
while [ "$divisor" -lt "$numero" ]; do
    # Un resto nulo demuestra que el número es compuesto y permite terminar antes.
    if [ $((numero % divisor)) -eq 0 ]; then
        primo=0
        break
    fi
    divisor=$((divisor + 1))
done
printf 'Primo: %s\n' "$primo"

# Salida esperada:
#   Primo: 1
