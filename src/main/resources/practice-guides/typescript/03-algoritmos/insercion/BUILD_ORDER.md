# Ordenamiento por inserción — TypeScript 5.9

## Concepto

Ordena el mismo arreglo manteniendo un prefijo ascendente. Solo desplaza valores estrictamente mayores; conserva el orden relativo de iguales.

## Bottom-up

1. `insercion.ts` — Firma insercion; bucle desde índice uno; guardar actual; desplazar mayores; colocar actual.
2. En el mismo archivo o una copia temporal, comprobar: Añadir en una copia un cliente para [5,1,3,3,2] y un arreglo vacío.

## Top-down

1. `insercion.ts` — Partir del caso esperado: Añadir en una copia un cliente para [5,1,3,3,2] y un arreglo vacío.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Firma insercion; bucle desde índice uno; guardar actual; desplazar mayores; colocar actual.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --noEmit insercion.ts
```

Este archivo exporta una función sin invocarla. Para ejecutarla, usa un cliente temporal en una copia.

Resultado esperado:

```text
Sin salida propia. El arreglo del cliente temporal debe quedar [1,2,3,3,5].
```

## Reto

Contar desplazamientos con entrada descendente.

Esta guía se consulta, no se mecanografía.
