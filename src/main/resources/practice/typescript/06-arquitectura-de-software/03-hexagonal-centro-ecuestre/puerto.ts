// El puerto de salida define lo que necesita el caso de uso.

import { Reserva } from "./dominio";
export interface Reservas {
    existe(r: Reserva): boolean;
    guardar(r: Reserva): void;
}
