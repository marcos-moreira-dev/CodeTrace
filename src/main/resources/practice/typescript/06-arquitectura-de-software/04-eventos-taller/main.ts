// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

import { Bus } from "./bus";
import { Taller } from "./taller";
import { Mostrador } from "./mostrador";
const bus = new Bus();
new Mostrador(bus);
bus.suscribir(e => console.log(`Registrar orden ${e.orden}`));
const taller = new Taller(bus);
taller.terminar(7);
taller.terminar(7);

// Salida esperada:
// Avisar orden 7
// Registrar orden 7
