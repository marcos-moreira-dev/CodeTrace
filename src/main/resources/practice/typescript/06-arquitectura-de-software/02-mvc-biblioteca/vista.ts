// La vista presenta un resultado; no modifica el modelo.

export class Vista {
    mostrar(exito: boolean): void {
        console.log(exito ? "Prestamo registrado" : "No disponible");
    }
}
