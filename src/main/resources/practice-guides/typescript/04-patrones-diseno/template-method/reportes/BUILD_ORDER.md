# Template Method — TypeScript 5.9

## Concepto

ProcesoReporte fija validación, encabezado, detalle y pie; las subclases especializan pasos. TypeScript no posee modificador final para métodos. CSV admite títulos simples y rechaza comillas, coma y saltos.

## Bottom-up

1. `Reportes.ts` — Definir ProcesoReporte, ReporteTexto y ReporteCsv.
2. `MainTemplateMethod.ts` — Comprobar ambos formatos con ventas y 15 y el caso inventario,8.

## Top-down

1. `MainTemplateMethod.ts` — Bosquejar el uso y resultado: Comprobar ambos formatos con ventas y 15 y el caso inventario,8.
2. `Reportes.ts` — Definir ProcesoReporte, ReporteTexto y ReporteCsv.
3. `MainTemplateMethod.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Reportes.ts MainTemplateMethod.ts
node dist/MainTemplateMethod.js
```

Resultado esperado:

```text
== ventas ==
Total: 15
titulo,total
ventas,15
```

## Reto

Probar título con coma en una copia y comparar con Strategy.

Esta guía se consulta, no se mecanografía.
