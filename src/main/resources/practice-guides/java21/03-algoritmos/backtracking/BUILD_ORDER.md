# Cuatro reinas

El arreglo guarda una columna por fila; solo se consulta el prefijo ya asignado. Al retroceder, la siguiente candidata sobrescribe la posición: no hace falta limpiar el arreglo.

## Bottom-up

1. `CuatroReinas.java`

Define soluciones(n), caso base, validación de columna/diagonal y llamada recursiva; finalmente main.

## Top-down

Bosqueja el contrato de `CuatroReinas.java` y un ejemplo de entrada/salida; después implementa los pasos internos. No necesitas dividirlo en archivos artificiales.

## Híbrido

Define soluciones(n), caso base, validación de columna/diagonal y llamada recursiva; finalmente main. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

Para n=4 predice las dos soluciones [1,3,0,2] y [2,0,3,1].

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
