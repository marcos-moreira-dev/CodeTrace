import { Bus } from "./bus";
// El consumidor reacciona al evento sin depender del taller.
export class Mostrador {
    constructor(bus: Bus) { bus.suscribir(e => console.log(`Avisar orden ${e.orden}`)); }
}
