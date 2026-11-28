// El mediador dirige mensajes; los participantes no se llaman entre sí.
export interface Participante { recibir(mensaje: string): void; }
export class Sala {
    private miembros = new Map<string, Participante>();
    registrar(nombre: string, miembro: Participante): void {
        if (this.miembros.has(nombre)) throw new Error("Nombre duplicado");
        this.miembros.set(nombre, miembro);
    }
    enviar(origen: string, destino: string, mensaje: string): boolean {
        if (!this.miembros.has(origen)) return false;
        const receptor = this.miembros.get(destino);
        if (!receptor) return false;
        receptor.recibir(`${origen}: ${mensaje}`);
        return true;
    }
}
