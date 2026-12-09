# Lista enlazada circular simple — Python

## Concepto

El último nodo apunta al primero. Rotar cambia la referencia al último; recorrer por cantidad evita seguir indefinidamente el anillo.

## Bottom-up

1. `lista.py` — Nodo genérico, ListaCircular, agregar, rotar y valores.
2. `main.py` — Agregar Ana, Luis y Mia; rotar y comprobar el nuevo orden.

## Top-down

1. `main.py` — Bosquejar el cliente: Agregar Ana, Luis y Mia; rotar y comprobar el nuevo orden.
2. `lista.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo genérico, ListaCircular, agregar, rotar y valores.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
['Luis', 'Mia', 'Ana']
```

## Reto

Dibujar el enlace del primer nodo en una lista de un elemento y tras la segunda inserción.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
