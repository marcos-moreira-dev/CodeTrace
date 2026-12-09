# Inserción binaria — Python

## Concepto

La búsqueda binaria encuentra una posición en el prefijo ordenado mediante el límite superior. Reduce comparaciones, pero no elimina los desplazamientos cuadráticos en el peor caso.

## Bottom-up

1. `insercion_binaria.py` — Implementar ordenar: buscar posición, desplazar e insertar.
2. `main.py` — Ordenar [5,1,3,3,2] y comprobar entrada vacía.

## Top-down

1. `main.py` — Bosquejar el cliente: Ordenar [5,1,3,3,2] y comprobar entrada vacía.
2. `insercion_binaria.py` — Implementar ordenar: buscar posición, desplazar e insertar.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Ordenar [5,1,3,3,2] y comprobar entrada vacía.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

## Reto

Trazar la inserción de una clave igual a otra y justificar la estabilidad.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
