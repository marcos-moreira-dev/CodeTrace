# Pila LIFO — Python

## Concepto

La última entrada es la primera que sale. Python usa list con append y pop al final; una excepción distingue una extracción inválida de un dato legítimo.

## Bottom-up

1. `pila.py` — Pila, datos, apilar y desapilar.
2. `main.py` — Apilar 10, 20, 30; extraer 30, 20, 10 y comprobar el error al vaciar.

## Top-down

1. `main.py` — Bosquejar el cliente: Apilar 10, 20, 30; extraer 30, 20, 10 y comprobar el error al vaciar.
2. `pila.py` — Definir el contrato que importa el cliente e implementar sus operaciones: Pila, datos, apilar y desapilar.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
LIFO y pila vacía verificados
```

## Reto

Añadir una operación de consulta de la cima solo en una copia.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
