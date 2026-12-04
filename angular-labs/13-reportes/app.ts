import { Component, computed, signal } from '@angular/core';
import { csv, filtrar } from './ventas';

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  readonly sucursal = signal('Todas');
  readonly desde = signal('');
  readonly hasta = signal('');
  readonly grafico = signal(false);
  readonly invalido = computed(() => Boolean(this.desde() && this.hasta() && this.desde() > this.hasta()));
  // computed mantiene informe, totales y descarga sincronizados con los filtros.
  readonly filas = computed(() => this.invalido() ? [] : filtrar(this.sucursal(), this.desde(), this.hasta()));
  readonly total = computed(() => this.filas().reduce((s, v) => s + v.importe, 0));

  descargar(): void {
    if (this.invalido() || this.filas().length === 0) return;
    const url = URL.createObjectURL(new Blob([csv(this.filas())], { type: 'text/csv;charset=utf-8' }));
    const enlace = document.createElement('a');
    enlace.href = url;
    enlace.download = 'reporte-demo.csv';
    enlace.click();
    setTimeout(() => URL.revokeObjectURL(url), 1000);
  }
}
