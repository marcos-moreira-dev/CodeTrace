import { Component, signal } from '@angular/core';
import { FormArray, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { totalCentavos, subtotal, usd } from './cotizacion';

@Component({
  selector: 'app-root', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './app.html', styleUrl: './app.css',
})
export class App {
  readonly etapas = signal(false);
  readonly paso = signal(1);
  readonly mensaje = signal('');
  readonly usd = usd;
  readonly subtotal = subtotal;

  crearConcepto(nombre = '', cantidad = 1, precio = 0) {
    return new FormGroup({
      nombre: new FormControl(nombre, { nonNullable: true, validators: [Validators.required, Validators.pattern(/\S/)] }),
      cantidad: new FormControl(cantidad, { nonNullable: true, validators: [Validators.required, Validators.min(1), Validators.max(100)] }),
      precio: new FormControl(precio, { nonNullable: true, validators: [Validators.required, Validators.min(0), Validators.max(100000)] }),
    });
  }
  // FormArray permite que la cotización contenga un número variable de servicios.
  readonly conceptos = new FormArray([
    this.crearConcepto('Cambio de aceite', 1, 35),
    this.crearConcepto('Filtro', 1, 12),
  ]);
  readonly form = new FormGroup({
    cliente: new FormControl('Cliente demo', { nonNullable: true, validators: [Validators.required, Validators.pattern(/\S/)] }),
    vehiculo: new FormControl('Sedán de ejemplo', { nonNullable: true, validators: [Validators.required, Validators.pattern(/\S/)] }),
    conceptos: this.conceptos,
  });
  total(): number { return totalCentavos(this.conceptos.getRawValue()); }
  agregar(): void { this.conceptos.push(this.crearConcepto()); }
  quitar(indice: number): void { if (this.conceptos.length > 1) this.conceptos.removeAt(indice); }
  siguiente(): void {
    this.form.controls.cliente.markAsTouched();
    this.form.controls.vehiculo.markAsTouched();
    if (this.form.controls.cliente.valid && this.form.controls.vehiculo.valid) this.paso.set(2);
  }
  guardar(): void {
    this.form.markAllAsTouched();
    if (this.form.invalid) { this.mensaje.set('Revisa los campos obligatorios y los importes.'); return; }
    this.mensaje.set('Cotización ficticia preparada: ' + usd(this.total()) + '. No es una factura.');
  }
  cambiarEtapas(valor: boolean): void { this.etapas.set(valor); this.paso.set(1); this.mensaje.set(''); }
}
