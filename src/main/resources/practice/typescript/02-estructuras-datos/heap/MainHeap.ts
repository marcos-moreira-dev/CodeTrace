// CodeTrace | Referencia: TypeScript 5.9 / ES2022 / Node.js 24
// Compilar: tsc --strict --target ES2022 --module commonjs MainHeap.ts
// Ejecutar: node MainHeap.js
// Desde la carpeta del ejercicio, en una copia.

import { MinHeap } from "./MinHeap";

/**
 * Cliente de una cola de prioridad con un heap binario.
 *
 * A diferencia de una cola FIFO, se atiende según prioridad numérica.
 * El heap está contenido en un arreglo, pero el cliente solo conoce
 * insertar/extraer. Costos: O(log n) para ambas operaciones.
 */
// La extracción debe respetar prioridad numérica, no el orden de inserción.
const prioridades = new MinHeap();
for (const prioridad of [7, 2, 9, 1, 5]) prioridades.insertar(prioridad);
while (!prioridades.vacio) console.log(prioridades.extraer());

// Salida esperada:
//   1
//   2
//   5
//   7
//   9
