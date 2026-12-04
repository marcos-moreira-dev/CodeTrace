import { Component, computed, signal } from '@angular/core';
import { Detalle } from './detalle';
import { actualizar, Estado, ordenes } from './ordenes';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [Detalle],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  readonly registros = signal(ordenes);
  readonly id = signal<string | null>('OL-104');
  readonly pantallaDetalle = signal(false);
  // Seleccionar por id permite conservar la ficha cuando se actualiza una orden.
  readonly seleccionada = computed(() => this.registros().find(o => o.id === this.id()) ?? null);

  cambiar(estado: Estado): void {
    const id = this.id();
    if (id) this.registros.update(lista => actualizar(lista, id, estado));
  }
  cerrar(): void {
    this.id.set(null);
    this.pantallaDetalle.set(false);
  }
}
