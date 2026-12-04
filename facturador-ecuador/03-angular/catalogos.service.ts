import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';

export interface ClienteDatos {
  identificacion: string;
  nombre: string;
  activo: boolean;
}
export interface ClienteFila extends ClienteDatos { id: number; }
export interface ProductoDatos {
  codigo: string;
  descripcion: string;
  tipo: 'BIEN' | 'SERVICIO';
  precio: string;
  categoriaTributaria: 'DEMO_GRAVADO' | 'DEMO_CERO';
  activo: boolean;
}
export interface ProductoFila extends ProductoDatos { id: number; }

@Injectable({ providedIn: 'root' })
export class CatalogosService {
  private readonly http = inject(HttpClient);
  clientes() { return this.http.get<ClienteFila[]>('/api/catalogos/clientes'); }
  productos() { return this.http.get<ProductoFila[]>('/api/catalogos/productos'); }

  // POST crea una entidad; PUT actualiza el registro identificado en la URL.
  guardarCliente(datos: ClienteDatos, id: number | null) {
    return id === null ? this.http.post<ClienteFila>('/api/catalogos/clientes', datos)
      : this.http.put<ClienteFila>('/api/catalogos/clientes/' + id, datos);
  }
  guardarProducto(datos: ProductoDatos, id: number | null) {
    return id === null ? this.http.post<ProductoFila>('/api/catalogos/productos', datos)
      : this.http.put<ProductoFila>('/api/catalogos/productos/' + id, datos);
  }
}
