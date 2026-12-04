import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-historial', standalone: true, imports: [RouterLink],
  template: `
    <h1>Historial de servicios</h1>
    <p>Consulta el historial de cada solicitud y su constancia ficticia desde el detalle.</p>
    <a routerLink="/">Volver a mis solicitudes</a>
  `,
})
export class Historial {}
