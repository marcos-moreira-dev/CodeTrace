# Union-Find — TypeScript 5.9

## Concepto

Compresión de caminos y unión por tamaño mantienen componentes. Se presuponen índices válidos; no se reconstruyen rutas.

## Bottom-up

1. `UnionFind.ts` — Padres, tamaños, raiz, unir, conectados y componentes.
2. `MainUnionFind.ts` — Unir 0-1 y 1-2; repetir 0-2 y comprobar tres componentes.

## Top-down

1. `MainUnionFind.ts` — Bosquejar el cliente y resultado: Unir 0-1 y 1-2; repetir 0-2 y comprobar tres componentes.
2. `UnionFind.ts` — Definir e implementar el contrato requerido: Padres, tamaños, raiz, unir, conectados y componentes.
3. `MainUnionFind.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist UnionFind.ts MainUnionFind.ts
node dist/MainUnionFind.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Componentes: 3
```

## Reto

Distinguir representantes de aristas.

Esta guía se consulta, no se mecanografía.
