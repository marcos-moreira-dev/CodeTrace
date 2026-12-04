import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Solicitud } from './solicitud';

@Injectable({ providedIn: 'root' })
export class SolicitudesService {
  private readonly http = inject(HttpClient);
  // HttpClient devuelve un Observable: la petición se realiza al suscribirse.
  // El JSON está servido por la propia aplicación, no por una API externa.
  cargar() { return this.http.get<Solicitud[]>('recursos/solicitudes.json'); }
}
