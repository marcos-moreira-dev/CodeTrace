# Trie — JavaScript ES2022

## Concepto

Map de hijos y marca final. for...of itera puntos de código Unicode, no necesariamente grafemas.

## Bottom-up

1. `Trie.js` — Nodo, Trie, insertar, nodo, contiene y prefijo. Exportar el contrato necesario con module.exports.
2. `main.js` — Insertar casa y casco; verificar cas como prefijo pero no palabra.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Insertar casa y casco; verificar cas como prefijo pero no palabra.
2. `Trie.js` — Definir el comportamiento que necesita el cliente: Nodo, Trie, insertar, nodo, contiene y prefijo.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Trie.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Trie OK
```

Esta guía se consulta, no se mecanografía.
