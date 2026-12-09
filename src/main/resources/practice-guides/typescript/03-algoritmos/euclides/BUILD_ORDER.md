# Algoritmo de Euclides — TypeScript 5.9

## Concepto

mcd admite enteros seguros no negativos y aplica mcd(a,b)=mcd(b,a mod b) hasta que b es cero. La referencia devuelve 0 para (0,0).

## Bottom-up

1. `euclides.ts` — Definir mcd; validar argumentos; iterar resto y reasignaciones; retornar a.
2. En el mismo archivo o una copia temporal, comprobar: En una copia, añadir cliente para mcd(48,18), mcd(9,0) y mcd(0,0).

## Top-down

1. `euclides.ts` — Partir del caso esperado: En una copia, añadir cliente para mcd(48,18), mcd(9,0) y mcd(0,0).
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Definir mcd; validar argumentos; iterar resto y reasignaciones; retornar a.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --noEmit euclides.ts
```

Este archivo exporta una función sin invocarla. Para ejecutarla, usa un cliente temporal en una copia.

Resultado esperado:

```text
Sin salida propia. El cliente temporal debería obtener 6, 9 y 0.
```

## Reto

Trazar restos 12,6,0; probar un argumento negativo.

Esta guía se consulta, no se mecanografía.
