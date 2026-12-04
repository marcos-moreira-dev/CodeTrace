import { Component, computed, signal } from '@angular/core';
import { resumen, sucursales } from './datos';

@Component({
  selector: 'app-resumen',
  standalone: true,
  template: `
    <h1>Resumen de operaciones</h1>
    <p>Indicadores ficticios de Óptica Horizonte.</p>
    <label for="sucursal">Sucursal</label>
    <select id="sucursal" #selector (change)="filtro.set(selector.value)" [value]="filtro()">
      <option>Todas</option>
      @for (s of sucursales; track s.nombre) { <option>{{ s.nombre }}</option> }
    </select>
    <div class="metricas">
      <article><small>Órdenes</small><strong>{{ total().ordenes }}</strong></article>
      <article><small>Pendientes</small><strong>{{ total().pendientes }}</strong></article>
      <article><small>Entregadas</small><strong>{{ total().entregadas }}</strong></article>
    </div>
    <section class="panel">
      <h2>Órdenes por sucursal</h2>
      <!-- El ancho porcentual de la barra representa el dato, no una imagen estática. -->
      @for (s of visibles(); track s.nombre) {
        <div class="grafico">
          <span>{{ s.nombre }}</span>
          <div class="pista"><div class="relleno" [style.width.%]="s.ordenes / maximo * 100"></div></div>
          <strong>{{ s.ordenes }}</strong>
        </div>
      }
    </section>
  `,
  styles: [`
    label { margin-right: 10px; }
    .metricas { display: grid; grid-template-columns: repeat(3, minmax(0, 1fr)); gap: 16px; margin: 24px 0; }
    article, .panel { background: white; border: 1px solid #ccdbe0; border-radius: 8px; padding: 20px; }
    article strong { display: block; font-size: 36px; color: #245b70; }
    .grafico { display: grid; grid-template-columns: 60px minmax(0, 1fr) 34px; align-items: center; gap: 12px; margin-block: 14px; }
    .pista { height: 18px; background: #e7eef1; border-radius: 3px; }
    .relleno { height: 100%; background: #4a8296; border-radius: 3px; }
    @media (max-width: 550px) { .metricas { grid-template-columns: 1fr; } }
  `]
})
export class Resumen {
  readonly sucursales = sucursales;
  readonly maximo = Math.max(...sucursales.map(s => s.ordenes));
  readonly filtro = signal('Todas');
  readonly visibles = computed(() => sucursales.filter(s => this.filtro() === 'Todas' || s.nombre === this.filtro()));
  // La tarjeta y el gráfico se alimentan de la misma selección reactiva.
  readonly total = computed(() => resumen(this.visibles()));
}
