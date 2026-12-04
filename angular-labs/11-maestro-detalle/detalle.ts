import { Component, input, output } from '@angular/core';
import { Estado, Orden } from './ordenes';

@Component({
  selector: 'app-detalle',
  standalone: true,
  templateUrl: './detalle.html',
  styleUrl: './detalle.css',
})
export class Detalle {
  // input.required declara el dato que debe entregar el componente padre.
  readonly orden = input.required<Orden>();
  // output comunica una intención al padre, que conserva el estado de las órdenes.
  readonly cambiarEstado = output<Estado>();
  readonly cerrar = output<void>();
  readonly estados: Estado[] = ['Recibida', 'En laboratorio', 'Lista'];
}
