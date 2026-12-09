# Árbol binario de búsqueda — Python

## Concepto

Un BST conserva claves menores a la izquierda y mayores a la derecha. No se balancea automáticamente; sus operaciones de inserción y consulta dependen de la altura.

## Bottom-up

1. `arbol.py` — Nodo y ArbolBusqueda; insertar, contiene e inorden.
2. `main.py` — Insertar 8, 3, 10, 1, 6, 14, 4 y 7; comprobar 6 presente y 9 ausente.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar 8, 3, 10, 1, 6, 14, 4 y 7; comprobar 6 presente y 9 ausente.
2. `arbol.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo y ArbolBusqueda; insertar, contiene e inorden.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
[1, 3, 4, 6, 7, 8, 10, 14]
```

## Reto

Insertar claves ascendentes en una copia y comparar la forma con AVL.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
