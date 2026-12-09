# Lista doble circular — Python

## Concepto

Anterior y siguiente forman un anillo. El primer nodo apunta hacia atrás al último y el último hacia adelante al primero. El recorrido se limita por cantidad.

## Bottom-up

1. `lista.py` — Nodo genérico con ambos enlaces; ListaDobleCircular, agregar y valores en ambas direcciones.
2. `main.py` — Agregar 2, 3 y 5; verificar los recorridos directo e inverso.

## Top-down

1. `main.py` — Bosquejar el cliente: Agregar 2, 3 y 5; verificar los recorridos directo e inverso.
2. `lista.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo genérico con ambos enlaces; ListaDobleCircular, agregar y valores en ambas direcciones.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
[2, 3, 5] [5, 3, 2]
```

## Reto

Dibujar los cuatro enlaces que cambian al agregar un nodo a una lista no vacía.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
