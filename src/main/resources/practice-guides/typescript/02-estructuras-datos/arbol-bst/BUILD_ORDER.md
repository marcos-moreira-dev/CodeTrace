# BST genérico — TypeScript 5.9

## Concepto

El comparador decide el orden y la igualdad; no hay balanceo automático ni búsqueda pública. El recorrido inorden respeta el comparador.

## Bottom-up

1. `Arbol.ts` — Nodo<T>, constructor con comparador, insertar e inorden.
2. `MainArbolBST.ts` — Insertar 8,3,10,1,6,4,7 y mostrar el recorrido.

## Top-down

1. `MainArbolBST.ts` — Bosquejar el cliente y resultado: Insertar 8,3,10,1,6,4,7 y mostrar el recorrido.
2. `Arbol.ts` — Definir e implementar el contrato requerido: Nodo<T>, constructor con comparador, insertar e inorden.
3. `MainArbolBST.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Arbol.ts MainArbolBST.ts
node dist/MainArbolBST.js
```

Salida esperada (el formato de arreglos puede variar):

```text
[1, 3, 4, 6, 7, 8, 10]
```

## Reto

Comparar inserciones ascendentes con el AVL.

Esta guía se consulta, no se mecanografía.
