# Cinco ordenamientos — Python

## Concepto

Inserción, burbuja optimizada, mezcla, heap y quicksort modifican listas de enteros. El cliente comprueba resultados, no mide complejidad empírica ni demuestra estabilidad de objetos iguales.

## Bottom-up

1. `ordenamientos.py` — Implementar insercion, burbuja, mezcla, heap y rapido.
2. `main.py` — Probar copias de la misma entrada, listas vacías y repetidos.

## Top-down

1. `main.py` — Bosquejar el cliente: Probar copias de la misma entrada, listas vacías y repetidos.
2. `ordenamientos.py` — Implementar insercion, burbuja, mezcla, heap y rapido.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Probar copias de la misma entrada, listas vacías y repetidos.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Los cinco métodos imprimen [1, 2, 3, 5, 7, 8, 9].
```

## Reto

Trazar el peor caso de QuickSort con pivote final y datos ordenados; contar operaciones en una copia.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
