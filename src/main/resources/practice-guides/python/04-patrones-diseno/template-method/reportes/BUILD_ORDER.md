# Template Method — Python

## Concepto

ProcesoReporte fija la secuencia de validación, encabezado, detalle y pie. Las subclases especializan pasos; @final orienta al análisis estático, no impide sobrescritura dinámica.

## Bottom-up

1. `reporte.py` — Definir ProcesoReporte, ReporteTexto y ReporteCsv.
2. `main.py` — Ejecutar ambos formatos con titulo ventas y total 15.

## Top-down

1. `main.py` — Bosquejar el cliente: Ejecutar ambos formatos con titulo ventas y total 15.
2. `reporte.py` — Definir ProcesoReporte, ReporteTexto y ReporteCsv.
3. `main.py` — Completar las importaciones y comprobar el contrato.

Los bosquejos pueden no ejecutarse hasta completar las dependencias. No es necesario separar clases o funciones internas en archivos adicionales.

## Híbrido y comprobación

1. Reconstruir un contrato mínimo del módulo y probarlo con un cliente pequeño.
2. Completar el comportamiento: Ejecutar ambos formatos con titulo ventas y total 15.
3. Desde una copia de esta carpeta, ejecutar `python -B main.py` con Python 3.12 y contrastar las aserciones y la salida (sin generar __pycache__).

Resultado esperado:

```text
== ventas ==
Total: 15
titulo,total
ventas,15
```

## Reto

Comparar la variación por herencia con Strategy por composición.

Trabaja en una copia. Esta guía se consulta, no se mecanografía.
