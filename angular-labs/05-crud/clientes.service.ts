import { Injectable, signal } from '@angular/core';
import { Cliente, DatosCliente, iniciales, correoDuplicado } from './clientes';

// providedIn registra un servicio compartido por los componentes de la aplicación.
@Injectable({ providedIn: 'root' })
export class ClientesService {
  private readonly registros = signal<Cliente[]>(iniciales);
  readonly clientes = this.registros.asReadonly();
  private siguienteId = 4;

  guardar(datos: DatosCliente, id: number | null): boolean {
    if (correoDuplicado(this.registros(), datos.correo, id)) return false;
    const cliente = { ...datos, id: id ?? this.siguienteId++ };
    // update reemplaza la colección sin mutar el arreglo anterior.
    this.registros.update(lista => id === null ? [...lista, cliente] :
      lista.map(c => c.id === id ? cliente : c));
    return true;
  }
  eliminar(id: number): void {
    this.registros.update(lista => lista.filter(c => c.id !== id));
  }
}
