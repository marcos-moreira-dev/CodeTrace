# Strategy — Python

## Concepto

La política de cálculo es un Callable que recibe un subtotal. normal conserva el valor y promocion multiplica por 0.9. Se usan funciones, no jerarquías artificiales ni aritmética fiscal exacta.

## Bottom-up

1. `estrategias.py` — Definir Estrategia, normal y promocion.
2. `main.py` — Pasar ambas funciones a cobrar con subtotal 100.

## Top-down

1. `main.py` — Bosquejar el cliente: Pasar ambas funciones a cobrar con subtotal 100.
2. `estrategias.py` — Definir Estrategia, normal y promocion.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Pasar ambas funciones a cobrar con subtotal 100.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Normal: 100
Promoción: 90.0
```

## Reto

Agregar una estrategia en una copia sin cambiar cobrar.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
