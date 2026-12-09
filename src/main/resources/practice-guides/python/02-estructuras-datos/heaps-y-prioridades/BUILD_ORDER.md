# Heap y cola de prioridad — Python

## Concepto

La estructura heapq permite extraer la prioridad numérica menor. Una tupla (prioridad, secuencia, tarea) resuelve empates por llegada.

## Bottom-up

1. `cola_prioridad.py` — ColaPrioridad con contador y lista; encolar, extraer y vacia.
2. `main.py` — Encolar informe con prioridad 3, factura y correo con 1; extraer en orden de prioridad y llegada.

## Top-down

1. `main.py` — Bosquejar el cliente: Encolar informe con prioridad 3, factura y correo con 1; extraer en orden de prioridad y llegada.
2. `cola_prioridad.py` — Definir el contrato que importa el cliente e implementar sus operaciones: ColaPrioridad con contador y lista; encolar, extraer y vacia.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
['factura', 'correo', 'informe']
```

## Reto

Agregar dos tareas con prioridad igual; predecir el orden de llegada.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
