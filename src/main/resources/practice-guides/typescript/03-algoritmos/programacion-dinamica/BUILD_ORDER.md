# Cambio mínimo de monedas — TypeScript 5.9

## Concepto

DP calcula el mínimo número de monedas para cada monto anterior; permite reutilizar denominaciones positivas. Devuelve -1 si no hay solución. El cliente no implementa el voraz, solo lo contrasta conceptualmente.

## Bottom-up

1. `Monedas.ts` — Validar entrada; definir centinela, dp[0], bucles y retorno de minimo.
2. `MainMonedas.ts` — Calcular mínimo con monedas 1,3,4 y monto 6.

## Top-down

1. `MainMonedas.ts` — Bosquejar el resultado: Calcular mínimo con monedas 1,3,4 y monto 6.
2. `Monedas.ts` — Deducir e implementar el contrato: Validar entrada; definir centinela, dp[0], bucles y retorno de minimo.
3. `MainMonedas.ts` — Completar importaciones y verificar.

El boceto del cliente puede no compilar hasta completar el módulo.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Monedas.ts MainMonedas.ts
node dist/MainMonedas.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
Mínimo: 2
```

## Reto

Comparar 3+3 con 4+1+1 y probar un monto imposible.

Esta guía se consulta, no se mecanografía.
