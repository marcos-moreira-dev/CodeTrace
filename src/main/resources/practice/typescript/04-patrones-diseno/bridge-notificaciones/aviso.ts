// La abstracción conserva una referencia al medio: ambos pueden evolucionar por separado.
import { Medio } from "./medio";
export abstract class Aviso {
    constructor(protected medio: Medio) {}
    abstract enviar(texto: string): void;
}
export class Normal extends Aviso {
    enviar(texto: string): void { this.medio.enviar(texto); }
}
export class Urgente extends Aviso {
    enviar(texto: string): void { this.medio.enviar(`URGENTE: ${texto}`); }
}
