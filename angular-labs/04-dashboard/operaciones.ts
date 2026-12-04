import { Component } from '@angular/core';
import { sucursales } from './datos';

@Component({
  selector: 'app-operaciones',
  standalone: true,
  template: `
    <h1>Operaciones por sucursal</h1>
    <p>Vista operativa: pendientes y entregas.</p>
    <section class="registros">
      @for (s of sucursales; track s.nombre) {
        <article><h2>{{ s.nombre }}</h2>
          <p>{{ s.pendientes }} pendientes</p>
          <p>{{ s.entregadas }} entregadas</p>
          <progress [value]="s.entregadas" [max]="s.ordenes" [attr.aria-label]="'Entregas en ' + s.nombre"></progress>
        </article>
      }
    </section>
  `,
  styles: [`
    .registros { display: grid; gap: 14px; }
    article { padding: 20px; background: white; border: 1px solid #ccdbe0; border-radius: 8px; }
    h2 { font-size: 20px; }
    progress { width: 100%; accent-color: #34778b; }
  `]
})
export class Operaciones {
  readonly sucursales = sucursales;
}
