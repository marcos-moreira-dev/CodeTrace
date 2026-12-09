# Hash abierto — TypeScript 5.9

## Concepto

Sondeo lineal de capacidad fija. Actualizar no aumenta cantidad; sin borrado ni redimensionamiento. A y B no colisionan módulo 2; C sí empieza en la cubeta de A, pero la tabla está llena.

## Bottom-up

1. `HashAbierto.ts` — Entrada, capacidad, indice, poner y buscar.
2. `MainHashAbierto.ts` — Insertar A,B, actualizar A y buscar Z; rechazar C.

## Top-down

1. `MainHashAbierto.ts` — Bosquejar el cliente y resultado: Insertar A,B, actualizar A y buscar Z; rechazar C.
2. `HashAbierto.ts` — Definir e implementar el contrato requerido: Entrada, capacidad, indice, poner y buscar.
3. `MainHashAbierto.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist HashAbierto.ts MainHashAbierto.ts
node dist/MainHashAbierto.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Sondeo comprobado
```

## Reto

En una copia, probar A y C en una tabla de capacidad dos inicialmente vacía.

Esta guía se consulta, no se mecanografía.
