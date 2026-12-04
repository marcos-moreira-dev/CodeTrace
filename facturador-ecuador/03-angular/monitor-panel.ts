import { Component, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { usd } from './modelos';

interface Monitor {
  fecha: string;
  indicadores: { emitidas: number; autorizadas: number; pendientes: number; revision: number;
    totalAutorizado: string; recibido: string; saldo: string; };
  estados: { nombre: string; cantidad: number }[];
}
@Component({
  selector: 'app-monitor', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './monitor-panel.html', styleUrl: './monitor-panel.css',
})
export class MonitorPanel {
  private readonly http = inject(HttpClient);
  readonly fecha = new FormControl('2026-12-04', { nonNullable: true });
  readonly datos = signal<Monitor | null>(null);
  readonly ocupado = signal(false);
  readonly error = signal('');
  readonly usd = usd;
  constructor() { this.cargar(); }

  cargar(): void {
    if (!this.fecha.value || this.ocupado()) return;
    this.ocupado.set(true);
    this.error.set('');
    this.http.get<Monitor>('/api/monitor', { params: { fecha: this.fecha.value } }).subscribe({
      next: datos => { this.datos.set(datos); this.ocupado.set(false); },
      error: () => { this.error.set('No se pudieron consultar los indicadores.'); this.ocupado.set(false); },
    });
  }

  porcentaje(cantidad: number): number {
    return cantidad * 100 / Math.max(1, this.datos()?.indicadores.emitidas ?? 0);
  }
}
