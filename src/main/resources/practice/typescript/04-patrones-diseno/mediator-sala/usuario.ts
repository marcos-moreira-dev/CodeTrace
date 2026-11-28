import { Sala, Participante } from "./sala";
export class Usuario implements Participante {
    constructor(private nombre: string, private sala: Sala) { sala.registrar(nombre, this); }
    enviar(destino: string, mensaje: string): boolean { return this.sala.enviar(this.nombre, destino, mensaje); }
    recibir(mensaje: string): void { console.log(`${this.nombre} recibe ${mensaje}`); }
}
