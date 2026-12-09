# Trie de prefijos — Python

## Concepto

Un trie comparte caminos por caracteres y marca las palabras completas con fin. Un prefijo puede existir sin ser una palabra almacenada.

## Bottom-up

1. `trie.py` — Nodo con hijos y fin, Trie, insertar, _nodo, contiene y prefijo.
2. `main.py` — Insertar casa y casco; comprobar cas como prefijo no terminal, casa presente y cama ausente.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar casa y casco; comprobar cas como prefijo no terminal, casa presente y cama ausente.
2. `trie.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo con hijos y fin, Trie, insertar, _nodo, contiene y prefijo.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Trie de prefijos OK
```

## Reto

Dibujar los nodos compartidos c-a-s y las ramas finales.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
