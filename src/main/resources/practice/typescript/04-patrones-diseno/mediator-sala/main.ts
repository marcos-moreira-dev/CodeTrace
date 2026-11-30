// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

import { Sala } from "./sala";
import { Usuario } from "./usuario";
const sala = new Sala();
const ana = new Usuario("Ana", sala);
new Usuario("Luis", sala);
ana.enviar("Luis", "Hola");
console.log(ana.enviar("Eva", "Hola"));

// Salida esperada:
// Luis recibe Ana: Hola
// false
