// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

import { FabricaTipos } from "./tipo";
import { Arbol } from "./arbol";
const fabrica = new FabricaTipos();
const a = new Arbol(1, 2, fabrica.obtener("Ceibo", "Verde"));
const b = new Arbol(3, 4, fabrica.obtener("Ceibo", "Verde"));
new Arbol(5, 6, fabrica.obtener("Mango", "Verde"));
console.log(a.tipo === b.tipo);
console.log(a.x !== b.x);
console.log(fabrica.cantidad);

// Salida esperada:
// true
// true
// 2
