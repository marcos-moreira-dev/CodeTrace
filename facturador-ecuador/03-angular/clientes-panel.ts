import { Component, computed, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { CatalogosService, ClienteFila } from './catalogos.service';

@Component({
  selector: 'app-clientes', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './clientes-panel.html', styleUrl: './catalogos.css',
})
export class ClientesPanel {
  private readonly api = inject(CatalogosService);
  readonly filas = signal<ClienteFila[]>([]);
  readonly editando = signal<number | null>(null);
  readonly ocupado = signal(false);
  readonly abierto = signal(false);
  readonly error = signal('');
  readonly mensaje = signal('');
  readonly filtro = signal('');
  readonly visibles = computed(() => this.filas().filter(c =>
    (c.nombre + ' ' + c.identificacion).toLowerCase().includes(this.filtro().trim().toLowerCase())
  ));
  readonly form = new FormGroup({
    identificacion: new FormControl('', { nonNullable: true, validators: [Validators.pattern(/^CLIENTE-[A-Z0-9-]+$/), Validators.required, Validators.maxLength(40)] }),
    nombre: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.maxLength(120)] }),
    activo: new FormControl(true, { nonNullable: true }),
  });

  constructor() { this.cargar(); }
  cargar(): void {
    this.ocupado.set(true);
    this.error.set('');
    this.api.clientes().subscribe({
      next: filas => { this.filas.set(filas); this.ocupado.set(false); },
      error: e => this.fallar(e),
    });
  }
  abrir(c?: ClienteFila): void {
    this.editando.set(c?.id ?? null);
    this.form.reset(c ?? { identificacion: '', nombre: '', activo: true });
    this.error.set('');
    this.abierto.set(true);
  }
  guardar(): void {
    if (this.ocupado()) return;
    this.form.markAllAsTouched();
    if (this.form.invalid || !this.form.controls.nombre.value.trim()) {
      this.error.set('Usa CLIENTE-... y un nombre ficticio.');
      return;
    }
    this.ocupado.set(true);
    this.error.set('');
    this.api.guardarCliente(this.form.getRawValue(), this.editando()).subscribe({
      next: () => { this.abierto.set(false); this.mensaje.set('Cliente guardado.'); this.cargar(); },
      error: e => this.fallar(e),
    });
  }
  private fallar(e: HttpErrorResponse): void {
    this.error.set(e.error?.mensaje ?? 'No se pudo completar la operación.');
    this.ocupado.set(false);
  }
}
