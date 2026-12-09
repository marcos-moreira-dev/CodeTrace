# Mochila 0/1 — TypeScript 5.9

## Concepto

Cada artículo puede usarse a lo sumo una vez. dp[c] representa el máximo valor con capacidad c. El recorrido descendente impide reutilizar el artículo de la iteración actual. Costo O(nC), seudopolinómico.

## Bottom-up

1. `mochila_01.ts` — Validar dimensiones y capacidad; crear dp; recorrer artículos y validar; actualizar capacidades en orden descendente; retornar dp[C]; probar.
2. En el mismo archivo o una copia temporal, comprobar: Capacidad 8, pesos 2,3,4,5 y valores 3,4,5,8; elegir pesos 3 y 5.

## Top-down

1. `mochila_01.ts` — Partir del caso esperado: Capacidad 8, pesos 2,3,4,5 y valores 3,4,5,8; elegir pesos 3 y 5.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Validar dimensiones y capacidad; crear dp; recorrer artículos y validar; actualizar capacidades en orden descendente; retornar dp[C]; probar.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist mochila_01.ts
node dist/mochila_01.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
Valor máximo: 12
```

## Reto

Trazar una tabla de dp y explicar por qué ascender permitiría repetir artículos.

Esta guía se consulta, no se mecanografía.
