// El visitante reúne la regla de multa sin modificar las clases de elementos.
import { Libro, Revista, Visitante } from "./elementos";
export class Multa implements Visitante {
    libro(l: Libro): number { return l.dias * 2; }
    revista(r: Revista): number { return r.dias; }
}
