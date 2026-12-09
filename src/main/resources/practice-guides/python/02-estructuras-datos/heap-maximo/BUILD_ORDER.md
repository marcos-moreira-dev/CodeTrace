# Heap máximo — Python

## Concepto

El heap máximo mantiene cada padre mayor o igual a sus hijos. Su arreglo no queda totalmente ordenado; la extracción sucesiva recupera valores de mayor a menor.

## Bottom-up

1. `heap.py` — HeapMaximo, datos, insertar con ascenso y extraer con descenso.
2. `main.py` — Insertar 4, 1, 9, 7, 2 y extraer 9, 7, 4, 2, 1.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar 4, 1, 9, 7, 2 y extraer 9, 7, 4, 2, 1.
2. `heap.py` — Definir el contrato que importa el cliente e implementar sus operaciones: HeapMaximo, datos, insertar con ascenso y extraer con descenso.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Max heap correcto
```

## Reto

Dibujar el árbol después de cada inserción; el padre de i existe solo si i > 0 y los hijos si sus índices están dentro del arreglo.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
