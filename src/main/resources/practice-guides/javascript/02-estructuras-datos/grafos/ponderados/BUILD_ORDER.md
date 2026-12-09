# Grafo ponderado — JavaScript ES2022

## Concepto

Map de listas de aristas dirigidas. Acepta pesos finitos, incluso negativos; no calcula rutas ni añade arcos inversos.

## Bottom-up

1. `GrafoPonderado.js` — GrafoPonderado, conectar y vecinos (copia de aristas). Exportar el contrato necesario con module.exports.
2. `main.js` — Construir GYE→UIO 12, GYE→CUE 18 y UIO→CUE 8; comprobar ausencia de salidas de CUE.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Construir GYE→UIO 12, GYE→CUE 18 y UIO→CUE 8; comprobar ausencia de salidas de CUE.
2. `GrafoPonderado.js` — Definir el comportamiento que necesita el cliente: GrafoPonderado, conectar y vecinos (copia de aristas).
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check GrafoPonderado.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ { destino: 'UIO', peso: 12 }, { destino: 'CUE', peso: 18 } ]
```

Esta guía se consulta, no se mecanografía.
