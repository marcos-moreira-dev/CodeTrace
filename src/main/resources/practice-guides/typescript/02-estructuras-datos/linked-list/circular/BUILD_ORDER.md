# Lista circular simple — TypeScript 5.9

## Concepto

El último apunta al primero; rotar cambia la referencia al último. Se recorre por cantidad, no hasta null.

## Bottom-up

1. `ListaCircular.ts` — Nodo autorreferente, ultimo, cantidad, agregar, rotar y valores.
2. `MainListaCircular.ts` — Comprobar vacía; agregar Ana,Luis,Mia y rotar.

## Top-down

1. `MainListaCircular.ts` — Bosquejar el cliente y resultado: Comprobar vacía; agregar Ana,Luis,Mia y rotar.
2. `ListaCircular.ts` — Definir e implementar el contrato requerido: Nodo autorreferente, ultimo, cantidad, agregar, rotar y valores.
3. `MainListaCircular.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist ListaCircular.ts MainListaCircular.ts
node dist/MainListaCircular.js
```

Salida esperada (el formato de arreglos puede variar):

```text
[ 'Luis', 'Mia', 'Ana' ]
```

## Reto

Dibujar un único nodo y luego dos.

Esta guía se consulta, no se mecanografía.
