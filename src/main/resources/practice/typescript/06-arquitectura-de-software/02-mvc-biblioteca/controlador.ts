// El controlador coordina la solicitud, el modelo y la vista.

import { Biblioteca } from "./modelo";
import { Vista } from "./vista";
export class Controlador {
    constructor(private modelo: Biblioteca, private vista: Vista) {}
    prestar(titulo: string): void { this.vista.mostrar(this.modelo.prestar(titulo)); }
}
