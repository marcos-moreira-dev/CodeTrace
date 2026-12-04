import { Component, computed, signal } from '@angular/core';
import { buscar, Producto } from './productos';

@Component({
  selector: 'app-root',
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  readonly texto = signal('');
  readonly categoria = signal('Todas');
  readonly disponibles = signal(false);
  readonly listado = signal(false);
  readonly seleccionado = signal<Producto | null>(null);

  // computed vuelve a filtrar las herramientas cuando cambia cualquier criterio.
  readonly visibles = computed(() => buscar(this.texto(), this.categoria(), this.disponibles()));

  limpiar(): void {
    this.texto.set('');
    this.categoria.set('Todas');
    this.disponibles.set(false);
    this.seleccionado.set(null);
  }
}
