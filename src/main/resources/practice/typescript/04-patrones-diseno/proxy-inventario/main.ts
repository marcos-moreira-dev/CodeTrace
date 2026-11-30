// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js
import { InventarioReal } from "./inventario";
import { InventarioProtegido } from "./proxy";
const real = new InventarioReal();
try { new InventarioProtegido(real, false).consultar(); }
catch (error: unknown) { if (error instanceof Error) console.log(error.message); }
console.log(new InventarioProtegido(real, true).consultar());
// Salida esperada:
// Acceso denegado
// 12
