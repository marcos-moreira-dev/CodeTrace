# Inserción binaria — TypeScript 5.9

## Concepto

Busca límite superior en el prefijo ordenado; los desplazamientos siguen siendo cuadráticos en peor caso. Elegir después de iguales conserva estabilidad.

## Bottom-up

1. `InsercionBinaria.ts` — Definir ordenar; buscar posición en [0,i); desplazar e insertar.
2. `MainInsercionBinaria.ts` — Ordenar 5,1,3,3,2; verificar vacío.

## Top-down

1. `MainInsercionBinaria.ts` — Bosquejar el resultado: Ordenar 5,1,3,3,2; verificar vacío.
2. `InsercionBinaria.ts` — Deducir e implementar el contrato: Definir ordenar; buscar posición en [0,i); desplazar e insertar.
3. `MainInsercionBinaria.ts` — Completar importaciones y verificar.

El boceto del cliente puede no compilar hasta completar el módulo.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist InsercionBinaria.ts MainInsercionBinaria.ts
node dist/MainInsercionBinaria.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

## Reto

Comparar número de comparaciones y desplazamientos.

Esta guía se consulta, no se mecanografía.
