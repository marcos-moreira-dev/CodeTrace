# Cola enlazada — TypeScript 5.9

## Concepto

FIFO con extremos primero y ultimo. Al retirar el último nodo ambos extremos deben volver a null.

## Bottom-up

1. `ColaEnlazada.ts` — Nodo<T>, extremos, cantidad, encolar y desencolar.
2. `MainColaEnlazada.ts` — Encolar A,B, vaciar y reutilizar con C.

## Top-down

1. `MainColaEnlazada.ts` — Bosquejar el cliente y resultado: Encolar A,B, vaciar y reutilizar con C.
2. `ColaEnlazada.ts` — Definir e implementar el contrato requerido: Nodo<T>, extremos, cantidad, encolar y desencolar.
3. `MainColaEnlazada.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist ColaEnlazada.ts MainColaEnlazada.ts
node dist/MainColaEnlazada.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Cola enlazada verificada
```

## Reto

Comprobar extracción vacía en una copia.

Esta guía se consulta, no se mecanografía.
