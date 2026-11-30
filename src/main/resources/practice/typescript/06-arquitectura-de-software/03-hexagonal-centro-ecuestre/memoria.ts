// El adaptador implementa el puerto con una colección en memoria.

import { Reserva } from "./dominio";
import { Reservas } from "./puerto";
export class Memoria implements Reservas {
    private datos: Reserva[] = [];
    existe(r: Reserva): boolean { return this.datos.some(x => x.caballo === r.caballo && x.turno === r.turno); }
    guardar(r: Reserva): void { this.datos.push(r); }
}
