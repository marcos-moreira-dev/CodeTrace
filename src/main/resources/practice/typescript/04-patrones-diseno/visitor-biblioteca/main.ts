// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

import { Elemento, Libro, Revista } from "./elementos";
import { Multa } from "./multa";
const elementos: Elemento[] = [new Libro(3), new Revista(2)];
const multa = new Multa();
console.log(elementos.map(e => e.aceptar(multa)).join(", "));
console.log(elementos.reduce((s,e) => s + e.aceptar(multa), 0));

// Salida esperada:
// 6, 2
// 8
