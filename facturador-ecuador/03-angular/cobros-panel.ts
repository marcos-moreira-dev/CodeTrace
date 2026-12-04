import { Component, effect, inject, input, signal } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { decimalValido, usd } from './modelos';

interface Pago { id: number; importe: string; medio: string; fecha: string; }
interface Saldo {
  facturaId: number; total: string; recibido: string; saldo: string;
  estado: string; admiteCobros: boolean; pagos: Pago[];
}
interface Solicitud { importe: string; medio: string; claveSolicitud: string; }

@Component({
  selector: 'app-cobros', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './cobros-panel.html', styleUrl: './cobros-panel.css',
})
export class CobrosPanel {
  private readonly http = inject(HttpClient);
  readonly facturaId = input.required<number>();
  readonly datos = signal<Saldo | null>(null);
  readonly ocupado = signal(false);
  readonly error = signal('');
  readonly mensaje = signal('');
  readonly pendiente = signal<Solicitud | null>(null);
  readonly importe = new FormControl('', { nonNullable: true });
  readonly medio = new FormControl('DEMO_TRANSFERENCIA', { nonNullable: true });
  readonly usd = usd;

  constructor() { effect(() => this.cargar(this.facturaId())); }

  cargar(id = this.facturaId()): void {
    this.ocupado.set(true);
    this.error.set('');
    this.http.get<Saldo>('/api/cobros/' + id).subscribe({
      next: datos => {
        if (id !== this.facturaId()) return;
        this.datos.set(datos);
        this.ocupado.set(false);
      },
      error: () => { this.error.set('No se pudo consultar el saldo.'); this.ocupado.set(false); },
    });
  }

  registrar(): void {
    if (this.ocupado()) return;
    let solicitud = this.pendiente();
    if (!solicitud) {
      if (!this.datos()?.admiteCobros || !decimalValido(this.importe.value, 2)
          || Number(this.importe.value) <= 0) {
        this.error.set('Introduce un importe positivo con hasta dos decimales.');
        return;
      }
      solicitud = { importe: this.importe.value, medio: this.medio.value, claveSolicitud: crypto.randomUUID() };
      this.pendiente.set(solicitud);
    }
    const id = this.facturaId();
    this.ocupado.set(true);
    this.error.set('');
    this.mensaje.set('');
    this.http.post<Saldo>('/api/cobros/' + id, solicitud).subscribe({
      next: datos => {
        this.datos.set(datos);
        this.pendiente.set(null);
        this.importe.reset();
        this.mensaje.set('Cobro registrado. El comprobante original no cambió.');
        this.ocupado.set(false);
      },
      error: (e: HttpErrorResponse) => {
        this.ocupado.set(false);
        if ([400, 409].includes(e.status)) {
          this.pendiente.set(null);
          this.error.set(e.error?.mensaje ?? 'Cobro rechazado.');
        } else this.error.set('Resultado incierto. Reintenta el mismo cobro, no otro.');
      },
    });
  }
}
