// El memento conserva una copia, no una referencia a la lista mutable.
export type Instantanea = readonly string[];
export class Lista {
    private items: string[] = [];
    agregar(item: string): void { this.items.push(item); }
    guardar(): Instantanea { return Object.freeze([...this.items]); }
    restaurar(copia: Instantanea): void { this.items = [...copia]; }
    mostrar(): string { return this.items.join(", "); }
}
