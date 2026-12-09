# Lista doble circular — TypeScript 5.9

## Concepto

Anterior y siguiente cierran el anillo. Los recorridos se limitan a cantidad.

## Bottom-up

1. `ListaDobleCircular.ts` — Nodo con ambos enlaces, agregar y valores(inverso).
2. `MainListaDobleCircular.ts` — Agregar 2,3,5; comprobar directo e inverso.

## Top-down

1. `MainListaDobleCircular.ts` — Bosquejar el cliente y resultado: Agregar 2,3,5; comprobar directo e inverso.
2. `ListaDobleCircular.ts` — Definir e implementar el contrato requerido: Nodo con ambos enlaces, agregar y valores(inverso).
3. `MainListaDobleCircular.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist ListaDobleCircular.ts MainListaDobleCircular.ts
node dist/MainListaDobleCircular.js
```

Salida esperada (el formato de arreglos puede variar):

```text
[ 2, 3, 5 ]
```

## Reto

Dibujar los enlaces al añadir un nuevo nodo.

Esta guía se consulta, no se mecanografía.
