# Union-Find — Python

## Concepto

La estructura conserva componentes disjuntas mediante padres y tamaños. La compresión de caminos y unión por tamaño reducen el costo amortizado; no reconstruye rutas de un grafo.

## Bottom-up

1. `union_find.py` — UnionFind, constructor, raiz con compresión, unir y conectados.
2. `main.py` — Crear cinco elementos, unir 0-1 y 1-2, rechazar unión redundante 0-2 y verificar tres componentes.

## Top-down

1. `main.py` — Bosquejar el cliente: Crear cinco elementos, unir 0-1 y 1-2, rechazar unión redundante 0-2 y verificar tres componentes.
2. `union_find.py` — Definir el contrato que importa el cliente e implementar sus operaciones: UnionFind, constructor, raiz con compresión, unir y conectados.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Componentes: 3
```

## Reto

Dibujar los padres antes y después de raiz; distinguir representantes de aristas reales.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
