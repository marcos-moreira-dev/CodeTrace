# programacion-dinamica — TypeScript

minimo calcula dp por montos y usa un centinela para imposibles; no contiene una estrategia voraz.

Archivos: `MainMonedas.ts`, `Monedas.ts`.

## Bottom-up

Valida denominaciones → dp[0] → transición → retorno → MainMonedas.

## Top-down

Bosqueja `MainMonedas.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Monedas.ts`. Completa el cliente al final.

## Híbrido y comprobación

Para monedas 1,3,4 y monto 6 el mínimo es 2.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
