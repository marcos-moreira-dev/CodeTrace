# Strategy de puntuación — TypeScript 5.9

## Concepto y papel en el integrador

Regla es una función y puntos delega en ella. Los multiplicadores dos y tres son didácticos, no reglas oficiales ni el marcador de la partida.

Es una demostración adicional; la partida principal no importa este módulo.

## Bottom-up

1. `Reglas.ts` — Regla, casual, competitiva y puntos.
2. `MainReglas.ts` — Calcular puntos para dos victorias.

## Top-down

1. `MainReglas.ts` — Bosquejar el resultado: Calcular puntos para dos victorias.
2. `Reglas.ts` — Deducir el contrato e implementar: Regla, casual, competitiva y puntos.
3. `MainReglas.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Reglas.ts MainReglas.ts
node dist/MainReglas.js
```

Resultado esperado:

```text
Casual: 4 puntos
Competitivo: 6 puntos
```

## Reto

Añadir otra función en una copia.

Esta guía se consulta, no se mecanografía.
