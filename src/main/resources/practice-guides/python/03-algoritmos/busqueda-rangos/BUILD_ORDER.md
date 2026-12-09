# Búsqueda de límites — Python

## Concepto

Sobre una lista ascendente, lower_bound devuelve la primera posición con valor mayor o igual y upper_bound la primera estrictamente mayor. El intervalo semiabierto contiene las apariciones; no se ordena la entrada.

## Bottom-up

1. `limites.py` — Implementar ambos límites mediante búsqueda binaria sobre [lo, hi).
2. `main.py` — Comprobar los límites de 3 y la posición de 4 en [1,3,3,3,5,9].

## Top-down

1. `main.py` — Bosquejar el cliente: Comprobar los límites de 3 y la posición de 4 en [1,3,3,3,5,9].
2. `limites.py` — Implementar ambos límites mediante búsqueda binaria sobre [lo, hi).
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Comprobar los límites de 3 y la posición de 4 en [1,3,3,3,5,9].
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

## Reto

Probar lista vacía y objetivos fuera del rango.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
