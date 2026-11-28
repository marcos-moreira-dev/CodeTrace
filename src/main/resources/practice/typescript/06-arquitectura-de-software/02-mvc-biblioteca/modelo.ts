// El modelo mantiene el estado y las reglas del préstamo.

export class Biblioteca {
    private prestados = new Set<string>();
    prestar(titulo: string): boolean {
        if (this.prestados.has(titulo)) return false;
        this.prestados.add(titulo);
        return true;
    }
}
