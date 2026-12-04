import { Component, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CarritoService } from './carrito.service';
import { productos, usd } from './productos';

@Component({
  selector: 'app-root', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './app.html', styleUrl: './app.css',
})
export class App {
  readonly carrito = inject(CarritoService);
  readonly productos = productos;
  readonly usd = usd;
  readonly resumen = signal(false);
  readonly mensaje = signal('');
  readonly pedido = new FormGroup({
    nombre: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.pattern(/\S/)] }),
    retiro: new FormControl('Retiro en local', { nonNullable: true, validators: [Validators.required] }),
  });

  confirmar(): void {
    this.pedido.markAllAsTouched();
    if (this.pedido.invalid || !this.carrito.unidades()) return;
    this.mensaje.set('Pedido de demostración confirmado por ' + usd(this.carrito.importe()) + '.');
    this.carrito.vaciar();
    this.pedido.reset();
  }
}
