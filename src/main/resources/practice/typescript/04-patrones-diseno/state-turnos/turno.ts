// El contexto delega la transición al estado actual.
import { Estado, Pendiente } from "./estado";
export class Turno {
    private estado: Estado = new Pendiente();
    atender(): void { this.estado = this.estado.atender(); }
    get nombre(): string { return this.estado.nombre; }
}
