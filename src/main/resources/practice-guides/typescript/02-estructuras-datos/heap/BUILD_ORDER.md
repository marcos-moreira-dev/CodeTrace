# Heap mínimo — TypeScript 5.9

## Concepto

Cada padre es menor o igual que sus hijos; extraer atiende la prioridad numérica menor. No es FIFO.

## Bottom-up

1. `MinHeap.ts` — Datos, insertar con ascenso, extraer con descenso y getter vacio.
2. `MainHeap.ts` — Insertar 7,2,9,1,5; extraer hasta vaciar.

## Top-down

1. `MainHeap.ts` — Bosquejar el cliente y resultado: Insertar 7,2,9,1,5; extraer hasta vaciar.
2. `MinHeap.ts` — Definir e implementar el contrato requerido: Datos, insertar con ascenso, extraer con descenso y getter vacio.
3. `MainHeap.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist MinHeap.ts MainHeap.ts
node dist/MainHeap.js
```

Salida esperada (el formato de arreglos puede variar):

```text
1
2
5
7
9
```

## Reto

Comparar con HeapMaximo; el padre existe solo para i>0.

Esta guía se consulta, no se mecanografía.
