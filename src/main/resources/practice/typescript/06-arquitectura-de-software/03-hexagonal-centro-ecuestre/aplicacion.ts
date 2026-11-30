// El caso de uso depende del puerto abstracto, no del adaptador.

import { Reserva, valida } from "./dominio";
import { Reservas } from "./puerto";
export class Reservar {
    constructor(private readonly repo: Reservas) {}
    ejecutar(r: Reserva): boolean {
        if (!valida(r) || this.repo.existe(r)) return false;
        this.repo.guardar(r);
        return true;
    }
}
