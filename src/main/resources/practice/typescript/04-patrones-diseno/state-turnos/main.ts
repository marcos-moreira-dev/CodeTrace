// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js
import { Turno } from "./turno";
const turno = new Turno();
console.log(turno.nombre);
turno.atender(); turno.atender();
console.log(turno.nombre);
// Salida esperada:
// Pendiente
// Atendido
