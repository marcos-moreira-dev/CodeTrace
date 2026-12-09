# Template Method — TypeScript 5.9

## Concepto y papel en el integrador

Reporte fija generar como concatenación de encabezado y detalle. Las subclases especializan pasos; TypeScript no impide sobrescribir generar. No valida los títulos ni produce un archivo CSV real.

Es una demostración adicional; la partida principal no importa este módulo.

## Bottom-up

1. `Reportes.ts` — Reporte, ReporteTexto y ReporteCsv.
2. `MainReportes.ts` — Generar texto y representación CSV con de_dust2 y siete puntos.

## Top-down

1. `MainReportes.ts` — Bosquejar el resultado: Generar texto y representación CSV con de_dust2 y siete puntos.
2. `Reportes.ts` — Deducir el contrato e implementar: Reporte, ReporteTexto y ReporteCsv.
3. `MainReportes.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Reportes.ts MainReportes.ts
node dist/MainReportes.js
```

Resultado esperado:

```text
Texto: Partida de_dust2: CT=7
CSV: mapa,rondasCt;de_dust2,7
```

## Reto

Contrastar los pasos por herencia con Strategy.

Esta guía se consulta, no se mecanografía.
