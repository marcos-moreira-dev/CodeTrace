# Búsqueda de rangos — TypeScript 5.9

## Concepto

lowerBound encuentra la primera posición con valor >= x; upperBound la primera con valor > x. Ambos requieren arreglo ascendente y devuelven una posición entre cero y longitud.

## Bottom-up

1. `LimitesOrdenados.ts` — Definir lowerBound y upperBound usando el intervalo semiabierto [lo, hi).
2. `MainLimitesOrdenados.ts` — Buscar 3 y 4 en [1,3,3,3,5,9] y verificar límites.

## Top-down

1. `MainLimitesOrdenados.ts` — Bosquejar el resultado: Buscar 3 y 4 en [1,3,3,3,5,9] y verificar límites.
2. `LimitesOrdenados.ts` — Deducir e implementar el contrato: Definir lowerBound y upperBound usando el intervalo semiabierto [lo, hi).
3. `MainLimitesOrdenados.ts` — Completar importaciones y verificar.

El boceto del cliente puede no compilar hasta completar el módulo.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist LimitesOrdenados.ts MainLimitesOrdenados.ts
node dist/MainLimitesOrdenados.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

## Reto

Probar arreglo vacío y clave mayor que todos.

Esta guía se consulta, no se mecanografía.
