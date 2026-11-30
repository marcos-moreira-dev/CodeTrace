// La presentación conecta las capas y traduce el resultado a una salida visible.
// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

import { Producto } from "./producto";
import { Repositorio } from "./repositorio";
import { Ventas } from "./servicio";
const repo = new Repositorio();
repo.guardar(new Producto("Tomate", 10));
const ventas = new Ventas(repo);
console.log(`Stock: ${ventas.vender("Tomate", 3)}`);

// Salida esperada:
// Stock: 7
