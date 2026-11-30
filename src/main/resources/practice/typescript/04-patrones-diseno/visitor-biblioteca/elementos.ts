// Cada elemento selecciona la operación correspondiente a su tipo concreto.
export interface Visitante { libro(libro: Libro): number; revista(revista: Revista): number; }
export interface Elemento { aceptar(v: Visitante): number; }
export class Libro implements Elemento {
    constructor(readonly dias: number) {}
    aceptar(v: Visitante): number { return v.libro(this); }
}
export class Revista implements Elemento {
    constructor(readonly dias: number) {}
    aceptar(v: Visitante): number { return v.revista(this); }
}
