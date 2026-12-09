# Hash por direccionamiento abierto — Python

## Concepto

El sondeo lineal busca una celda a partir de hash(clave) módulo capacidad. Una actualización de la misma clave no aumenta la cantidad. No implementa eliminación ni redimensionamiento.

## Bottom-up

1. `tabla.py` — TablaHashAbierta, poner con sondeo y buscar con parada al encontrar None.
2. `main.py` — Insertar A y B en dos celdas, actualizar A, buscar una ausente y rechazar C por tabla llena.

## Top-down

1. `main.py` — Bosquejar el cliente: Insertar A y B en dos celdas, actualizar A, buscar una ausente y rechazar C por tabla llena.
2. `tabla.py` — Definir el contrato que importa el cliente e implementar sus operaciones: TablaHashAbierta, poner con sondeo y buscar con parada al encontrar None.
3. `main.py` — Completar y comprobar el recorrido original.

No es necesario separar los tipos internos en nuevos archivos. Los primeros bocetos pueden no ejecutarse hasta completar el módulo.

## Híbrido y comprobación

Construye primero una operación pequeña, verifica su comportamiento en una copia y añade las demás hasta poder ejecutar el cliente completo. Con Python 3.12, desde la carpeta de la unidad, ejecuta `python -B main.py` (sin generar archivos __pycache__).

Salida esperada:

```text
Tabla llena controlada
```

## Reto

El cliente no fija una colisión concreta: el hash de cadenas puede variar entre procesos. Para estudiar una colisión, encuentra dos claves cuyo resto coincida dentro de la misma ejecución.

Trabaja sobre una copia. Esta guía se consulta, no se mecanografía.
