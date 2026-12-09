# Grafo dirigido ponderado — Python

## Concepto

Una arista conserva destino y peso. GrafoPonderado almacena listas de adyacencia; acepta pesos finitos, incluidos negativos. No calcula caminos mínimos ni inserta automáticamente aristas inversas.

## Bottom-up

1. `grafo.py` — Arista inmutable, GrafoPonderado, conectar y vecinos.
2. `main.py` — Conectar GYE a UIO (12) y CUE (18), y UIO a CUE (8); comprobar CUE sin vecinos salientes.

## Top-down

1. `main.py` — Bosquejar el cliente: Conectar GYE a UIO (12) y CUE (18), y UIO a CUE (8); comprobar CUE sin vecinos salientes.
2. `grafo.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Arista inmutable, GrafoPonderado, conectar y vecinos.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Adyacencias: (Arista(destino='UIO', peso=12), Arista(destino='CUE', peso=18))
```

## Reto

Añadir un arco inverso con un peso distinto y observar las adyacencias.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
