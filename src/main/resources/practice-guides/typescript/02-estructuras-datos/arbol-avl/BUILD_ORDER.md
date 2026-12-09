# Árbol AVL — TypeScript 5.9

## Concepto

El factor de balance es la altura izquierda menos la derecha. Las rotaciones restauran el rango [-1,1]. Se implementa inserción, recorrido y validación, no búsqueda pública.

## Bottom-up

1. `ArbolAVL.ts` — Nodo; h y actualizar; giros derecha/izquierda; insertar; inorden y validar.
2. `MainArbolAVL.ts` — Insertar 1..15, verificar orden y altura no mayor que cinco.

## Top-down

1. `MainArbolAVL.ts` — Bosquejar el cliente y resultado: Insertar 1..15, verificar orden y altura no mayor que cinco.
2. `ArbolAVL.ts` — Definir e implementar el contrato requerido: Nodo; h y actualizar; giros derecha/izquierda; insertar; inorden y validar.
3. `MainArbolAVL.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist ArbolAVL.ts MainArbolAVL.ts
node dist/MainArbolAVL.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Altura AVL: 4
```

## Reto

Dibujar el giro izquierdo al insertar 1,2,3.

Esta guía se consulta, no se mecanografía.
