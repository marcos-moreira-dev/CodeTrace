# Strategy de economía — TypeScript 5.9

## Concepto y papel en el integrador

Politica describe un plan para un saldo recibido. Economia delega a la función elegida; no posee ni cambia el saldo.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `Economia.ts` — Politica, eco, equipo y Economia.plan.
2. `MainEconomia.ts` — Comparar dos políticas con 1500 créditos.

## Top-down

1. `MainEconomia.ts` — Bosquejar el resultado: Comparar dos políticas con 1500 créditos.
2. `Economia.ts` — Deducir el contrato e implementar: Politica, eco, equipo y Economia.plan.
3. `MainEconomia.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Economia.ts MainEconomia.ts
node dist/MainEconomia.js
```

Resultado esperado:

```text
Eco: guardar 1500 créditos
Equipo: asignar 1500 créditos virtuales
```

## Reto

Cambiar la política conservando la entrada.

Esta guía se consulta, no se mecanografía.
