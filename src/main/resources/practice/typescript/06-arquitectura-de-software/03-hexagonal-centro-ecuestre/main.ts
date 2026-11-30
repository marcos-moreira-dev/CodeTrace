// El punto de composición inyecta el adaptador al caso de uso.
// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

import { Reservar } from "./aplicacion";
import { Memoria } from "./memoria";
const caso = new Reservar(new Memoria());
const r = { caballo: "Luna", turno: 10 };
console.log(caso.ejecutar(r));
console.log(caso.ejecutar(r));

// Salida esperada:
// true
// false
