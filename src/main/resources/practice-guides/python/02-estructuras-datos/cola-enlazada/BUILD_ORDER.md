# Cola enlazada — Python

## Concepto

Una cola FIFO con nodos mantiene primero y ultimo para insertar y retirar en tiempo constante. Al vaciarla debe restablecer ambos extremos.

## Bottom-up

1. `cola.py` — Nodo, ColaEnlazada y extremos; encolar y desencolar.
2. `main.py` — Insertar A y B, vaciar, insertar C y volver a vaciar.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar A y B, vaciar, insertar C y volver a vaciar.
2. `cola.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Nodo, ColaEnlazada y extremos; encolar y desencolar.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
FIFO enlazada correcta
```

## Reto

Comprobar que primero y ultimo sean None al retirar el último elemento.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
