# Árbol AVL — Python

## Concepto

AVL es un árbol de búsqueda autoequilibrado. El factor de balance de cada nodo es la altura izquierda menos la derecha; debe permanecer entre -1 y 1. El módulo implementa inserción, recorrido inorden y validación de alturas; no expone una operación de búsqueda.

## Bottom-up

1. `avl.py` — Nodo, altura y actualizar; giros a derecha e izquierda; insertar, inorden y validar.
2. `main.py` — Insertar enteros de 1 a 15 y comprobar orden y altura.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar enteros de 1 a 15 y comprobar orden y altura.
2. `avl.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo, altura y actualizar; giros a derecha e izquierda; insertar, inorden y validar.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Altura AVL: 4
```

## Reto

Insertar 1, 2 y 3; identificar el giro izquierdo. La validación recorre el árbol completo y no tiene el costo de una inserción.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
