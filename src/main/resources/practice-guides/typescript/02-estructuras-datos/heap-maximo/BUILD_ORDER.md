# Heap máximo — TypeScript 5.9

## Concepto

Cada padre es mayor o igual que sus hijos. No se ordena todo el arreglo. El índice padre se calcula solo cuando i>0.

## Bottom-up

1. `HeapMaximo.ts` — Arreglo, insertar con ascenso y extraer con descenso.
2. `MainHeapMaximo.ts` — Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.

## Top-down

1. `MainHeapMaximo.ts` — Bosquejar el cliente y resultado: Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.
2. `HeapMaximo.ts` — Definir e implementar el contrato requerido: Arreglo, insertar con ascenso y extraer con descenso.
3. `MainHeapMaximo.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist HeapMaximo.ts MainHeapMaximo.ts
node dist/MainHeapMaximo.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Heap máximo OK
```

## Reto

Dibujar el arreglo como árbol.

Esta guía se consulta, no se mecanografía.
