import { Component, signal } from '@angular/core';
import { especialidades, precioUSD } from './catalogo';

@Component({
  selector: 'app-root',
  // Cada pantalla conserva HTML y CSS separados para estudiar su composición.
  standalone: true,
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  readonly especialidades = especialidades;
  readonly precioUSD = precioUSD;

  // signal conserva la variante de composición; el template reacciona al cambio.
  readonly variante = signal<'dividida' | 'centrada' | 'servicios'>('dividida');

  // El menú móvil se controla con estado local, sin servicio ni biblioteca externa.
  readonly menuAbierto = signal(false);

  cambiarVariante(variante: 'dividida' | 'centrada' | 'servicios'): void {
    this.variante.set(variante);
  }
}
