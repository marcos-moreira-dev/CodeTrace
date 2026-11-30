// Compilar: tsc --strict --target ES2022 --module commonjs main.ts
// Ejecutar: node main.js
import { Consola, Registro } from "./medio";
import { Normal, Urgente } from "./aviso";
new Normal(new Consola()).enviar("Pedido listo");
new Urgente(new Registro()).enviar("Revisar stock");
// Salida esperada:
// Pedido listo
// [REGISTRO] URGENTE: Revisar stock
