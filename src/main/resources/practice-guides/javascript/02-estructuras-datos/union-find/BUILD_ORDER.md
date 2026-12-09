# Union-Find — JavaScript ES2022

## Concepto

Compresión de caminos y unión por tamaño mantienen componentes; no representan rutas reales del grafo. Se presupone índice válido.

## Bottom-up

1. `UnionFind.js` — UnionFind, raiz, unir, conectados y componentes. Exportar el contrato necesario con module.exports.
2. `main.js` — Unir 0-1 y 1-2; repetir 0-2 y comprobar tres componentes.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Unir 0-1 y 1-2; repetir 0-2 y comprobar tres componentes.
2. `UnionFind.js` — Definir el comportamiento que necesita el cliente: UnionFind, raiz, unir, conectados y componentes.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check UnionFind.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Componentes: 3
```

Esta guía se consulta, no se mecanografía.
