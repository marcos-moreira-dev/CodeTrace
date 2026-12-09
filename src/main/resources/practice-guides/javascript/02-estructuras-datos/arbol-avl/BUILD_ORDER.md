# Árbol AVL — JavaScript ES2022

## Concepto

El balance de cada nodo debe permanecer entre -1 y 1. Las rotaciones conservan el orden; no hay búsqueda pública.

## Bottom-up

1. `ArbolAVL.js` — Nodo, altura, actualizar, rotaciones, insertar, inorden y validar. Exportar el contrato necesario con module.exports.
2. `main.js` — Insertar 1..15 y verificar inorden y altura.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Insertar 1..15 y verificar inorden y altura.
2. `ArbolAVL.js` — Definir el comportamiento que necesita el cliente: Nodo, altura, actualizar, rotaciones, insertar, inorden y validar.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check ArbolAVL.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Altura AVL: 4
```

Esta guía se consulta, no se mecanografía.
