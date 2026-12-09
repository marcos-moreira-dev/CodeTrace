# Grafo ponderado — TypeScript 5.9

## Concepto

Map de listas salientes; admite pesos finitos negativos y arcos repetidos. vecinos copia cada arista; no calcula caminos ni agrega inversas.

## Bottom-up

1. `GrafoPonderado.ts` — Arista, mapa, conectar y vecinos.
2. `MainGrafoPonderado.ts` — Conectar GYE→UIO 12, GYE→CUE 18, UIO→CUE 8; verificar dos salidas de GYE y ninguna de CUE.

## Top-down

1. `MainGrafoPonderado.ts` — Bosquejar el cliente y resultado: Conectar GYE→UIO 12, GYE→CUE 18, UIO→CUE 8; verificar dos salidas de GYE y ninguna de CUE.
2. `GrafoPonderado.ts` — Definir e implementar el contrato requerido: Arista, mapa, conectar y vecinos.
3. `MainGrafoPonderado.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist GrafoPonderado.ts MainGrafoPonderado.ts
node dist/MainGrafoPonderado.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Dos aristas: destino UIO peso 12 y destino CUE peso 18.
```

## Reto

Añadir un arco inverso y contrastar.

Esta guía se consulta, no se mecanografía.
