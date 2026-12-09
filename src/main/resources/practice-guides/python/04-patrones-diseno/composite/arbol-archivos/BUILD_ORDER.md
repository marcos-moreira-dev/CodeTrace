# Composite — Python

## Concepto

Archivo y Carpeta comparten bytes(); una carpeta suma recursivamente los tamaños de sus hijos. El modelo presupone un árbol acíclico: solo rechaza ciclos directos.

## Bottom-up

1. `elementos.py` — Definir Elemento, Archivo y Carpeta con agregar y bytes.
2. `main.py` — Crear proyecto/src con dos archivos y un README de 20 bytes.

## Top-down

1. `main.py` — Bosquejar el cliente: Crear proyecto/src con dos archivos y un README de 20 bytes.
2. `elementos.py` — Definir Elemento, Archivo y Carpeta con agregar y bytes.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Crear proyecto/src con dos archivos y un README de 20 bytes.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
Bytes: 220
```

## Reto

Calcular 120+80+20 y explicar por qué un ciclo indirecto no está cubierto.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
