// El estado intrínseco es inmutable y se comparte entre instancias.
export type TipoArbol = Readonly<{ especie: string; color: string }>;
export class FabricaTipos {
    private tipos = new Map<string, TipoArbol>();
    obtener(especie: string, color: string): TipoArbol {
        const clave = JSON.stringify([especie, color]);
        let tipo = this.tipos.get(clave);
        if (!tipo) { tipo = Object.freeze({ especie, color }); this.tipos.set(clave, tipo); }
        return tipo;
    }
    get cantidad(): number { return this.tipos.size; }
}
