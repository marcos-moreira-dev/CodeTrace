# Trie — TypeScript 5.9

## Concepto

Map de hijos por puntos de código Unicode; terminal diferencia palabra completa de prefijo.

## Bottom-up

1. `Trie.ts` — Nodo, insertar, nodo, contiene y prefijo.
2. `MainTrie.ts` — Insertar casa y casco; comprobar cas como prefijo, no palabra.

## Top-down

1. `MainTrie.ts` — Bosquejar el cliente y resultado: Insertar casa y casco; comprobar cas como prefijo, no palabra.
2. `Trie.ts` — Definir e implementar el contrato requerido: Nodo, insertar, nodo, contiene y prefijo.
3. `MainTrie.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Trie.ts MainTrie.ts
node dist/MainTrie.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Prefijos comprobados
```

## Reto

Dibujar ramas compartidas.

Esta guía se consulta, no se mecanografía.
