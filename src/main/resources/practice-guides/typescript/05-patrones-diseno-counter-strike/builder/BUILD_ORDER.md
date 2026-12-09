# Builder — TypeScript 5.9

## Concepto y papel en el integrador

Configurador acumula opciones, valida mapa no vacío y rondas enteras positivas; construir entrega una copia congelada. No abre un servidor.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `Sala.ts` — Sala, opciones, mapa, rondas, rescate y construir.
2. `MainSala.ts` — Construir cs_office con 12 rondas y rescate activo.

## Top-down

1. `MainSala.ts` — Bosquejar el resultado: Construir cs_office con 12 rondas y rescate activo.
2. `Sala.ts` — Deducir el contrato e implementar: Sala, opciones, mapa, rondas, rescate y construir.
3. `MainSala.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Sala.ts MainSala.ts
node dist/MainSala.js
```

Resultado esperado:

```text
Sala: cs_office, rondas=12, rehenes=true
```

## Reto

Probar cero rondas y reutilizar el builder.

Esta guía se consulta, no se mecanografía.
