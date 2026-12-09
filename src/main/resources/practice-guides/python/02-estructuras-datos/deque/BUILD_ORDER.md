# Cola de doble extremo — Python

## Concepto

Deque admite inserción y extracción en los dos extremos. Aquí se envuelve collections.deque; no se implementan nodos ni un arreglo circular propio.

## Bottom-up

1. `deque.py` — Deque y su colección interna; insertar_primero, insertar_ultimo, quitar_primero y quitar_ultimo.
2. `main.py` — Insertar B, A al principio y C al final; extraer A, C, B.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar B, A al principio y C al final; extraer A, C, B.
2. `deque.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Deque y su colección interna; insertar_primero, insertar_ultimo, quitar_primero y quitar_ultimo.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Deque verificada
```

## Reto

Comparar qué operaciones representan FIFO o LIFO.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
