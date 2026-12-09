# Deque — TypeScript 5.9

## Concepto

Nodos dobles permiten insertar y quitar en ambos extremos en tiempo constante; no es una cola exclusivamente FIFO.

## Bottom-up

1. `DequeEnlazado.ts` — Nodo con dos enlaces, extremos, cuatro operaciones.
2. `MainDeque.ts` — Insertar B, A al inicio y C al final; retirar A,C,B.

## Top-down

1. `MainDeque.ts` — Bosquejar el cliente y resultado: Insertar B, A al inicio y C al final; retirar A,C,B.
2. `DequeEnlazado.ts` — Definir e implementar el contrato requerido: Nodo con dos enlaces, extremos, cuatro operaciones.
3. `MainDeque.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist DequeEnlazado.ts MainDeque.ts
node dist/MainDeque.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Deque correcta
```

## Reto

Identificar operaciones FIFO y LIFO.

Esta guía se consulta, no se mecanografía.
