import { Bus } from "./bus";
// El productor no conoce a los consumidores.
export class Taller {
    private listas = new Set<number>();
    constructor(private bus: Bus) {}
    terminar(orden: number): void {
        if (this.listas.has(orden)) return;
        this.listas.add(orden);
        this.bus.publicar(Object.freeze({ orden }));
    }
}
