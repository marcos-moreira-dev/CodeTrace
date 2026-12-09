# Template Method — JavaScript ES2022

## Concepto

ProcesoReporte define el orden de pasos y las subclases especializan encabezado y detalle. JS no impide sobrescribir ejecutar.

## Bottom-up

1. `Reportes.js` — ProcesoReporte, ReporteTexto y ReporteCsv. Exportar el contrato necesario con module.exports.
2. `main.js` — Ejecutar ambos formatos con ventas y 15.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Ejecutar ambos formatos con ventas y 15.
2. `Reportes.js` — Definir el comportamiento que necesita el cliente: ProcesoReporte, ReporteTexto y ReporteCsv.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Reportes.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
== ventas ==
Total: 15
titulo,total
ventas,15
```

Esta guía se consulta, no se mecanografía.
