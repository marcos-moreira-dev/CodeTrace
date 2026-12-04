import { Component, inject, input, output, signal, effect } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormControl, ReactiveFormsModule } from '@angular/forms';

type Escenario = 'ACEPTAR' | 'RECHAZAR' | 'RESPUESTA_PERDIDA';
interface Situacion {
  escenario: Escenario | null;
  estadoTarea: string;
  estadoSri: string;
  xmlDisponible: boolean;
}

@Component({
  selector: 'app-simulador', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './simulador-panel.html', styleUrl: './simulador-panel.css',
})
export class SimuladorPanel {
  private readonly http = inject(HttpClient);
  readonly facturaId = input.required<number>();
  readonly actualizado = output<void>();
  readonly situacion = signal<Situacion | null>(null);
  readonly ocupado = signal(false);
  readonly error = signal('');
  readonly escenario = new FormControl<Escenario>('ACEPTAR', { nonNullable: true });

  constructor() {
    effect(() => {
      const id = this.facturaId();
      this.cargar(id);
    });
  }

  cargar(id = this.facturaId()): void {
    this.ocupado.set(true);
    this.error.set('');
    this.http.get<Situacion>('/api/simulador/' + id + '/estado').subscribe({
      next: estado => {
        if (id !== this.facturaId()) return;
        this.situacion.set(estado);
        if (estado.escenario) this.escenario.setValue(estado.escenario);
        this.ocupado.set(false);
      },
      error: () => {
        this.ocupado.set(false);
        this.error.set('No se pudo consultar la tarea de simulación.');
      },
    });
  }

  procesar(): void {
    const id = this.facturaId();
    if (this.ocupado() || !this.situacion()) return;
    this.ocupado.set(true);
    const escenario = this.situacion()?.escenario ?? this.escenario.value;
    this.http.post('/api/simulador/' + id + '/procesar', { escenario }).subscribe({
      next: () => {
        this.actualizado.emit();
        this.cargar(id);
      },
      error: () => {
        this.ocupado.set(false);
        this.error.set('Resultado no confirmado. Consulta la tarea antes de reintentar.');
      },
    });
  }
}
