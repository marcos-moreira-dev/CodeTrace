# Adapter — TypeScript 5.9

## Concepto y papel en el integrador

TelemetriaLegada devuelve un valor ficticio de 42000 microsegundos. AdaptadorPing lo traduce a milisegundos enteros con Math.floor; no mide una red real.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `Ping.ts` — TelemetriaLegada, VistaPing y AdaptadorPing.
2. `MainPing.ts` — Consumir mostrar a través de VistaPing.

## Top-down

1. `MainPing.ts` — Bosquejar el resultado: Consumir mostrar a través de VistaPing.
2. `Ping.ts` — Deducir el contrato e implementar: TelemetriaLegada, VistaPing y AdaptadorPing.
3. `MainPing.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Ping.ts MainPing.ts
node dist/MainPing.js
```

Resultado esperado:

```text
Ping: 42 ms
```

## Reto

Distinguir la unidad original de la representación.

Esta guía se consulta, no se mecanografía.
