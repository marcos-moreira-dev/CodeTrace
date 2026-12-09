# Cambio mínimo de monedas — Python

## Concepto

El algoritmo voraz toma denominaciones mayores; la programación dinámica reutiliza soluciones de montos menores. Con monedas positivas y monto no negativo, DP devuelve el mínimo o -1 si no existe solución.

## Bottom-up

1. `monedas.py` — Definir validar, voraz y dinamica con tabla dp.
2. `main.py` — Comparar denominaciones 1, 3 y 4 para monto 6.

## Top-down

1. `main.py` — Bosquejar el cliente: Comparar denominaciones 1, 3 y 4 para monto 6.
2. `monedas.py` — Definir validar, voraz y dinamica con tabla dp.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Comparar denominaciones 1, 3 y 4 para monto 6.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Voraz: 3
Dinámica: 2
```

## Reto

Dibujar dp[0..6] y comparar 4+1+1 con 3+3.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
