# Factory Method — Python

## Concepto

El creador base prepara un reporte mediante un exportador producido por crear(). CreadorTexto decide el producto concreto; el cliente no lo instancia directamente.

## Bottom-up

1. `productos.py` — Definir Exportador y ExportadorTexto.
2. `creadores.py` — Definir CreadorExportadores y CreadorTexto.
3. `main.py` — Invocar preparar de CreadorTexto con Factura 001.

## Top-down

1. `main.py` — Bosquejar el cliente: Invocar preparar de CreadorTexto con Factura 001.
2. `creadores.py` — Definir CreadorExportadores y CreadorTexto.
3. `productos.py` — Definir Exportador y ExportadorTexto.
4. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Invocar preparar de CreadorTexto con Factura 001.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
TEXTO: Factura 001
```

## Reto

Añadir un exportador y su creador en una copia sin modificar preparar.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
