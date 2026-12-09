# Cola circular — Python

## Concepto

Una cola FIFO de capacidad fija reutiliza celdas mediante el índice (cabeza + cantidad) módulo capacidad. La cantidad distingue llena de vacía.

## Bottom-up

1. `cola.py` — ColaCircular: capacidad, arreglo, cabeza, contador; encolar, desencolar y len.
2. `main.py` — Encolar factura y correo, extraer factura, encolar respaldo y vaciar.

## Top-down

1. `main.py` — Bosquejar el cliente: Encolar factura y correo, extraer factura, encolar respaldo y vaciar.
2. `cola.py` — Definir el contrato que importa el cliente e implementar sus operaciones: ColaCircular: capacidad, arreglo, cabeza, contador; encolar, desencolar y len.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
correo respaldo
```

## Reto

El cliente original no fuerza que un índice vuelva a cero antes de vaciarse. En una copia llena tres celdas, extrae la primera e inserta otra para comprobar la vuelta circular.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
