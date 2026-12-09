# Lista simplemente enlazada — Python

## Concepto

Cada nodo referencia al siguiente. Insertar al inicio cambia la cabeza sin desplazar nodos; el recorrido termina al llegar a None.

## Bottom-up

1. `lista.py` — Nodo genérico, ListaSimple, insertar_inicio y valores.
2. `main.py` — Insertar Matemática, Estructuras y Redes al inicio.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar Matemática, Estructuras y Redes al inicio.
2. `lista.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo genérico, ListaSimple, insertar_inicio y valores.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
['Redes', 'Estructuras', 'Matemática']
```

## Reto

Dibujar la cabeza y los enlaces después de cada inserción; no confundir el orden de llegada con el recorrido.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
