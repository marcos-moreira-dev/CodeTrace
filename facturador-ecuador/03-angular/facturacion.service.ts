import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Borrador, BorradorSolicitud, Cliente, Producto, Solicitud, VistaPrevia } from './modelos';

@Injectable({ providedIn: 'root' })
export class FacturacionService {
  private readonly http = inject(HttpClient);

  // El proxy de desarrollo conserva un único origen para navegador y API.
  productos() { return this.http.get<Producto[]>('/api/productos'); }
  clientes() { return this.http.get<Cliente[]>('/api/clientes'); }
  calcular(solicitud: Solicitud) {
    return this.http.post<VistaPrevia>('/api/facturas/vista-previa', solicitud);
  }
  guardar(solicitud: BorradorSolicitud, id: number | null) {
    return id === null
      ? this.http.post<Borrador>('/api/borradores', solicitud)
      : this.http.put<Borrador>('/api/borradores/' + id, solicitud);
  }
  obtener(id: number) { return this.http.get<Borrador>('/api/borradores/' + id); }
}
