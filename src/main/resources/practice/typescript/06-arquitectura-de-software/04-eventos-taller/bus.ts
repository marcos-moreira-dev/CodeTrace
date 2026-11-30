// El bus entrega eventos tipados de forma síncrona dentro del proceso.
export type ReparacionLista = Readonly<{ orden: number }>;
export class Bus {
    private oyentes: Array<(e: ReparacionLista) => void> = [];
    suscribir(oyente: (e: ReparacionLista) => void): void { this.oyentes.push(oyente); }
    publicar(evento: ReparacionLista): void { for (const oyente of [...this.oyentes]) oyente(evento); }
}
