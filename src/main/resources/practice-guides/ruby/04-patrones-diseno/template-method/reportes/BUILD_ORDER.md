# Template Method — Ruby 3.3

## Concepto

ProcesoReporte fija validación, encabezado, detalle y pie; las subclases especializan pasos protegidos. Ruby no impide sobrescribir ejecutar.

## Bottom-up

1. `reporte.rb` — ProcesoReporte, ReporteTexto y ReporteCsv.
2. `main.rb` — Ejecutar ambos formatos con ventas y 15.

## Top-down

1. `main.rb` — Bosquejar el uso del colaborador: Ejecutar ambos formatos con ventas y 15.
2. `reporte.rb` — Definir e implementar los métodos necesarios: ProcesoReporte, ReporteTexto y ReporteCsv.
3. `main.rb` — Completar require_relative y verificar el recorrido original.

## Híbrido

1. Reconstruir una operación mínima del modelo y probarla en una copia.
2. Completar los métodos requeridos por el cliente.
3. Ejecutar el cliente original.

## Comprobación

Desde una copia de esta carpeta, con Ruby 3.3:

```sh
ruby -c reporte.rb
ruby -c main.rb
ruby main.rb
```

No requiere gemas externas. Los primeros comandos comprueban sintaxis; los bocetos top-down pueden no ejecutarse hasta completar colaboradores. require_relative resuelve la ruta respecto al archivo que carga el módulo.

Resultado esperado:

```text
== ventas ==
Total: 15
titulo,total
ventas,15
```

Esta guía se consulta, no se mecanografía.
