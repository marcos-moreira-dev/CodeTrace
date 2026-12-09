# Lista doblemente enlazada — Python

## Concepto

Cada nodo tiene referencias anterior y siguiente. El ejemplo agrega y quita por el extremo final; no ofrece inserción al principio. Los dos extremos permiten navegar en ambas direcciones.

## Bottom-up

1. `lista.py` — Nodo, ListaDoble, agregar_final, quitar_final, adelante y atras.
2. `main.py` — Agregar A, B y C; verificar recorridos, quitar C y comprobar cantidad dos.

## Top-down

1. `main.py` — Bosquejar el cliente: Agregar A, B y C; verificar recorridos, quitar C y comprobar cantidad dos.
2. `lista.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo, ListaDoble, agregar_final, quitar_final, adelante y atras.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
['A', 'B']
```

## Reto

Quitar todos los nodos y comprobar que ambos extremos vuelvan a None.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
