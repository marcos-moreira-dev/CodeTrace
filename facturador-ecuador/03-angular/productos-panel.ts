import { Component, computed, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { CatalogosService, ProductoFila } from './catalogos.service';
import { decimalValido, usd } from './modelos';

@Component({
  selector: 'app-productos', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './productos-panel.html', styleUrl: './catalogos.css',
})
export class ProductosPanel {
  private readonly api = inject(CatalogosService);
  readonly filas = signal<ProductoFila[]>([]);
  readonly editando = signal<number | null>(null);
  readonly ocupado = signal(false);
  readonly abierto = signal(false);
  readonly error = signal('');
  readonly mensaje = signal('');
  readonly filtro = signal('');
  readonly usd = usd;
  readonly visibles = computed(() => this.filas().filter(p =>
    (p.codigo + ' ' + p.descripcion).toLowerCase().includes(this.filtro().trim().toLowerCase())
  ));

  readonly form = new FormGroup({
    codigo: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.maxLength(40)] }),
    descripcion: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.maxLength(120)] }),
    tipo: new FormControl<'BIEN' | 'SERVICIO'>('BIEN', { nonNullable: true }),
    precio: new FormControl('0', { nonNullable: true }),
    categoriaTributaria: new FormControl<'DEMO_GRAVADO' | 'DEMO_CERO'>('DEMO_GRAVADO', { nonNullable: true }),
    activo: new FormControl(true, { nonNullable: true }),
  });

  constructor() { this.cargar(); }
  cargar(): void {
    this.ocupado.set(true);
    this.error.set('');
    this.api.productos().subscribe({
      next: filas => { this.filas.set(filas); this.ocupado.set(false); },
      error: e => this.fallar(e),
    });
  }
  abrir(p?: ProductoFila): void {
    this.editando.set(p?.id ?? null);
    this.form.reset(p ?? { codigo: '', descripcion: '', tipo: 'BIEN', precio: '0', categoriaTributaria: 'DEMO_GRAVADO', activo: true });
    this.error.set('');
    this.abierto.set(true);
  }
  guardar(): void {
    if (this.ocupado()) return;
    this.form.markAllAsTouched();
    const datos = this.form.getRawValue();
    if (this.form.invalid || !datos.codigo.trim() || !datos.descripcion.trim() || !decimalValido(datos.precio, 6)) {
      this.error.set('Revisa código, descripción y precio de hasta seis decimales.');
      return;
    }
    this.ocupado.set(true);
    this.error.set('');
    this.api.guardarProducto(datos, this.editando()).subscribe({
      next: () => { this.abierto.set(false); this.mensaje.set('Producto guardado.'); this.cargar(); },
      error: e => this.fallar(e),
    });
  }
  private fallar(e: HttpErrorResponse): void {
    this.error.set(e.error?.mensaje ?? 'No se pudo completar la operación.');
    this.ocupado.set(false);
  }
}
