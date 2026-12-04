# Inserción con búsqueda binaria

Busca la posición después de valores iguales en el prefijo y desplaza para abrir espacio. Reduce comparaciones, no el costo cuadrático de desplazamientos.

## Bottom-up

1. `InsercionBinaria.java`
2. `MainInsercionBinaria.java`

Conserva clave → busca posición en [0,i) → desplaza → escribe clave → cliente.

## Top-down

Bosqueja el uso en `MainInsercionBinaria.java`. Después escribe `InsercionBinaria.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Conserva clave → busca posición en [0,i) → desplaza → escribe clave → cliente. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

[5,1,3,3,2] termina [1,2,3,3,5].

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.

## Diagrama de ejecución

![Representación del algoritmo](algoritmo.svg)
