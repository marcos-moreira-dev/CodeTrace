# Tipos de grafos — Python

## Concepto

Dirección y ponderación son propiedades independientes. En la representación dict de dict, un grafo no dirigido almacena ambas direcciones; el método componentes usa BFS y solo admite no dirigidos.

## Bottom-up

1. `grafo.py` — Grafo, constructor, vertice, conectar, vecinos y componentes.
2. `main.py` — Comprobar A→B de peso 3.5 sin inversa; conectar A-B-C y un vértice aislado en otro grafo.

## Top-down

1. `main.py` — Bosquejar el cliente: Comprobar A→B de peso 3.5 sin inversa; conectar A-B-C y un vértice aislado en otro grafo.
2. `grafo.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Grafo, constructor, vertice, conectar, vecinos y componentes.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Aristas dirigidas: {'A': {'B': 3.5}, 'B': {}}
Componentes no dirigidas: 2
```

## Reto

Intentar componentes en un grafo dirigido y distinguir conectividad dirigida.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
