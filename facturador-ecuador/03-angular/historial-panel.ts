import { Component, computed, inject, signal } from '@angular/core';
import { CorreccionPanel } from './correccion-panel';
import { CobrosPanel } from './cobros-panel';
import { SimuladorPanel } from './simulador-panel';
import { SesionService } from './sesion.service';
import { FacturacionService } from './facturacion.service';
import { Documento, HistorialFila, usd } from './modelos';

@Component({
  selector: 'app-historial', standalone: true, imports: [SimuladorPanel, CobrosPanel, CorreccionPanel],
  templateUrl: './historial-panel.html', styleUrl: './historial-panel.css',
})
export class HistorialPanel {
  private readonly api = inject(FacturacionService);
  readonly sesion = inject(SesionService);
  readonly filas = signal<HistorialFila[]>([]);
  readonly documento = signal<Documento | null>(null);
  readonly filtro = signal('');
  readonly ocupado = signal(false);
  readonly error = signal('');
  readonly usd = usd;
  readonly visibles = computed(() => this.filas().filter(f =>
    (f.numero + ' ' + f.cliente + ' ' + f.estadoSri).toLowerCase().includes(this.filtro().toLowerCase())
  ));
  constructor() { this.cargar(); }

  cargar(): void {
    this.ocupado.set(true);
    this.error.set('');
    this.documento.set(null);
    this.api.historial().subscribe({
      next: filas => { this.filas.set(filas); this.ocupado.set(false); },
      error: () => this.fallar(),
    });
  }
  abrir(id: number): void {
    this.ocupado.set(true);
    this.error.set('');
    this.api.documento(id).subscribe({
      next: documento => { this.documento.set(documento); this.ocupado.set(false); },
      error: () => this.fallar(),
    });
  }
  refrescarDocumento(): void {
    const id = this.documento()?.factura.id;
    if (id === undefined) return;
    this.api.documento(id).subscribe({
      next: documento => {
        if (this.documento()?.factura.id !== id) return;
        this.documento.set(documento);
        this.filas.update(filas => filas.map(f => f.id === id ? documento.factura : f));
      },
      error: () => this.fallar(),
    });
  }
  private fallar(): void {
    this.error.set('No se pudo recuperar el documento. Actualiza la consulta.');
    this.ocupado.set(false);
  }
}
