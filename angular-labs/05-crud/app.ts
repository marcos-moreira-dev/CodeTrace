import { Component, computed, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { Cliente } from './clientes';
import { ClientesService } from './clientes.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [ReactiveFormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App {
  // inject obtiene el servicio del contenedor de Angular.
  private readonly servicio = inject(ClientesService);
  readonly busqueda = signal('');
  readonly editando = signal<number | null>(null);
  readonly abierto = signal(false);
  readonly dialogo = signal(false);
  readonly confirmar = signal<Cliente | null>(null);
  readonly mensaje = signal('');
  readonly error = signal('');
  readonly visibles = computed(() => this.servicio.clientes().filter(c =>
    (c.nombre + ' ' + c.correo).toLowerCase().includes(this.busqueda().trim().toLowerCase())
  ));
  readonly formulario = new FormGroup({
    nombre: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.pattern(/\S/)] }),
    correo: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.email] }),
    telefono: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.pattern(/^\d{7,15}$/)] }),
  });

  abrir(cliente?: Cliente): void {
    this.editando.set(cliente?.id ?? null);
    this.formulario.reset(cliente ?? { nombre: '', correo: '', telefono: '' });
    this.error.set('');
    this.abierto.set(true);
  }
  guardar(): void {
    this.formulario.markAllAsTouched();
    if (this.formulario.invalid) return;
    const datos = this.formulario.getRawValue();
    if (!this.servicio.guardar({ ...datos, nombre: datos.nombre.trim(), correo: datos.correo.trim() }, this.editando())) {
      this.error.set('Ya existe un cliente con ese correo.');
      return;
    }
    this.abierto.set(false);
    this.mensaje.set('Cliente guardado.');
  }
  eliminar(): void {
    const cliente = this.confirmar();
    if (!cliente) return;
    this.servicio.eliminar(cliente.id);
    if (this.editando() === cliente.id) this.abierto.set(false);
    this.confirmar.set(null);
    this.mensaje.set('Cliente eliminado.');
  }
}
