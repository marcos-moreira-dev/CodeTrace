# Adapter — Python

## Concepto

Un sensor legado entrega Fahrenheit y el cliente necesita Celsius. El adaptador traduce mediante composición sin cambiar el proveedor; el protocolo no ejecuta la conversión.

## Bottom-up

1. `conversor.py` — Definir SensorCelsius, TermometroLegado y Adaptador.
2. `main.py` — Pasar el adaptador de un termómetro de 77 Fahrenheit a mostrar(sensor).

## Top-down

1. `main.py` — Bosquejar el cliente: Pasar el adaptador de un termómetro de 77 Fahrenheit a mostrar(sensor).
2. `conversor.py` — Definir SensorCelsius, TermometroLegado y Adaptador.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Pasar el adaptador de un termómetro de 77 Fahrenheit a mostrar(sensor).
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Lectura: 25.0 °C
```

## Reto

Comprobar 32 Fahrenheit y distinguir contrato, adaptador y proveedor.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
