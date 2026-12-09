# Factory Method — TypeScript 5.9

## Concepto y papel en el integrador

CreadorReporte fija publicar y delega crear a subclases; cada producto es un objeto con exportar. El formato CSV es una representación simplificada en una sola línea, no un archivo generado.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `Exportadores.ts` — Exportador, CreadorReporte, CreadorTexto y CreadorCsv.
2. `MainExportadores.ts` — Publicar siete puntos en ambos formatos.

## Top-down

1. `MainExportadores.ts` — Bosquejar el resultado: Publicar siete puntos en ambos formatos.
2. `Exportadores.ts` — Deducir el contrato e implementar: Exportador, CreadorReporte, CreadorTexto y CreadorCsv.
3. `MainExportadores.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Exportadores.ts MainExportadores.ts
node dist/MainExportadores.js
```

Resultado esperado:

```text
Texto: CT=7
CSV: equipo,rondas;CT,7
```

## Reto

Añadir otro creador sin modificar publicar.

Esta guía se consulta, no se mecanografía.
