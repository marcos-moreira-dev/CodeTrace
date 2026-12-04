import { computed, Injectable, signal } from '@angular/core';
import { cambiarCantidad, Linea, Producto, total } from './productos';

// El carrito vive en un servicio: distintos componentes podrían compartirlo.
@Injectable({ providedIn: 'root' })
export class CarritoService {
  private readonly datos = signal<Linea[]>([]);
  readonly lineas = this.datos.asReadonly();
  readonly importe = computed(() => total(this.lineas()));
  readonly unidades = computed(() => this.lineas().reduce((s, l) => s + l.cantidad, 0));

  cambiar(producto: Producto, delta: number): void {
    this.datos.update(lista => cambiarCantidad(lista, producto, delta));
  }
  vaciar(): void { this.datos.set([]); }
}
