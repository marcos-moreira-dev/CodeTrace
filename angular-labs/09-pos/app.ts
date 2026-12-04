import { Component, computed, signal } from '@angular/core';
import { agregar, articulos, Articulo, Linea, total, usd } from './venta';

@Component({
  selector: 'app-root', standalone: true, templateUrl: './app.html', styleUrl: './app.css',
})
export class App {
  readonly categoria = signal('Todas');
  readonly compacto = signal(false);
  readonly lineas = signal<Linea[]>([]);
  readonly mensaje = signal('');
  readonly numero = signal(1);
  readonly pago = signal<'Efectivo' | 'Tarjeta'>('Efectivo');
  readonly usd = usd;
  // Los botones de venta muestran únicamente la categoría activa.
  readonly visibles = computed(() => articulos.filter(a =>
    this.categoria() === 'Todas' || a.categoria === this.categoria()
  ));
  readonly importe = computed(() => total(this.lineas()));

  sumar(articulo: Articulo): void {
    this.lineas.update(lista => agregar(lista, articulo));
    this.mensaje.set('');
  }
  quitar(id: string): void {
    this.lineas.update(lista => lista.map(l => l.articulo.id === id ?
      { ...l, cantidad: l.cantidad - 1 } : l).filter(l => l.cantidad > 0));
  }
  cobrar(): void {
    if (!this.lineas().length) return;
    this.mensaje.set('Venta simulada ' + this.numero() + ' · ' + usd(this.importe()) + ' · ' + this.pago());
    this.numero.update(n => n + 1);
    this.lineas.set([]);
  }
}
