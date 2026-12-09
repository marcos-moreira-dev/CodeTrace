# Cinco ordenamientos — TypeScript 5.9

## Concepto

Cinco algoritmos modifican el mismo arreglo. Las pruebas verifican corrección, vacío y repetidos, no tiempos ni estabilidad. Mezcla usa auxiliar; quicksort usa pivote final.

## Bottom-up

1. `Ordenadores.ts` — Implementar insercion, burbuja optimizada, mezcla, heap y rapido como funciones exportadas.
2. `MainOrdenamientos.ts` — Ejecutar cada método sobre copias de la misma entrada, además de vacíos y repetidos.

## Top-down

1. `MainOrdenamientos.ts` — Bosquejar el resultado: Ejecutar cada método sobre copias de la misma entrada, además de vacíos y repetidos.
2. `Ordenadores.ts` — Deducir e implementar el contrato: Implementar insercion, burbuja optimizada, mezcla, heap y rapido como funciones exportadas.
3. `MainOrdenamientos.ts` — Completar importaciones y verificar.

El boceto del cliente puede no compilar hasta completar el módulo.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Ordenadores.ts MainOrdenamientos.ts
node dist/MainOrdenamientos.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
Cinco líneas con [1, 2, 3, 5, 7, 8, 9], precedidas por Insercion, Burbuja, Mezcla, HeapSort y QuickSort.
```

## Reto

Comparar quicksort con entrada ascendente y mezcla.

Esta guía se consulta, no se mecanografía.
