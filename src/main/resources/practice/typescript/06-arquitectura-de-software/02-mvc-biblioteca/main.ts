// El cliente ensambla los tres componentes de MVC.
// tsc --strict --target ES2022 --module commonjs main.ts
// node main.js

import { Biblioteca } from "./modelo";
import { Vista } from "./vista";
import { Controlador } from "./controlador";
const controlador = new Controlador(new Biblioteca(), new Vista());
controlador.prestar("El principito");
controlador.prestar("El principito");

// Salida esperada:
// Prestamo registrado
// No disponible
