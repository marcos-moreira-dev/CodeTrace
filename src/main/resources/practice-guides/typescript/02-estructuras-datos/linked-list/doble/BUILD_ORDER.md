# Lista doble — TypeScript 5.9

## Concepto

Dos enlaces por nodo permiten navegación bidireccional y retirar el último en O(1). No existe inserción al comienzo en esta API.

## Bottom-up

1. `ListaDoble.ts` — Nodo, primero, ultimo, cantidad, agregarFinal, quitarFinal, adelante y atras.
2. `MainListaDoble.ts` — Agregar A,B,C, comprobar ambos sentidos y retirar C.

## Top-down

1. `MainListaDoble.ts` — Bosquejar el cliente y resultado: Agregar A,B,C, comprobar ambos sentidos y retirar C.
2. `ListaDoble.ts` — Definir e implementar el contrato requerido: Nodo, primero, ultimo, cantidad, agregarFinal, quitarFinal, adelante y atras.
3. `MainListaDoble.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist ListaDoble.ts MainListaDoble.ts
node dist/MainListaDoble.js
```

Salida esperada (el formato de arreglos puede variar):

```text
[ 'A', 'B' ]
```

## Reto

Vaciar y volver a insertar en una copia.

Esta guía se consulta, no se mecanografía.
