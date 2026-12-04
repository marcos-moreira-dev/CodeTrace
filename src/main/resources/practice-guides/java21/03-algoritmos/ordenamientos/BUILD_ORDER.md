# Cinco ordenamientos

Inserción y burbuja son iterativos; mezcla divide y combina, heap organiza un montículo, quick particiona. El cliente clona la misma entrada y comprueba resultados, no mide rendimiento.

## Bottom-up

1. `Ordenadores.java`
2. `MainOrdenamientos.java`

Inserción → burbuja → mezcla → heap → quick, ejecutando una comprobación tras cada método; finalmente el cliente comparativo.

## Top-down

Bosqueja el uso en `MainOrdenamientos.java`. Después escribe `Ordenadores.java` y completa los clientes. El bosquejo inicial puede no compilar.

## Híbrido

Inserción → burbuja → mezcla → heap → quick, ejecutando una comprobación tras cada método; finalmente el cliente comparativo. Comprueba el caso pequeño antes de incorporar la siguiente operación.

## Reto

Compara memoria, estabilidad y peor caso. No confundir la salida igual con el costo igual.

Compila en una copia de las referencias con los comandos de las cabeceras. Ejecuta el cliente y compara la salida esperada.
