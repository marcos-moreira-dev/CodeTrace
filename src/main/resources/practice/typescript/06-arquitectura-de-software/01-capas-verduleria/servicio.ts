// El servicio coordina el caso de uso; no realiza entrada ni salida de consola.

import { Repositorio } from "./repositorio";
export class Ventas {
    constructor(private readonly repo: Repositorio) {}
    vender(nombre: string, cantidad: number): number {
        const p = this.repo.buscar(nombre);
        p.vender(cantidad);
        this.repo.guardar(p);
        return p.disponible();
    }
}
