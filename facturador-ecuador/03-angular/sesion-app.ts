import { Component, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { SesionService } from './sesion.service';
import { App } from './app';

@Component({
  selector: 'app-root', standalone: true, imports: [ReactiveFormsModule, App],
  templateUrl: './sesion-app.html', styleUrl: './sesion-app.css',
})
export class SesionApp {
  readonly sesion = inject(SesionService);
  readonly ocupado = signal(true);
  readonly error = signal('');
  readonly form = new FormGroup({
    login: new FormControl('', { nonNullable: true, validators: [Validators.required] }),
    clave: new FormControl('', { nonNullable: true, validators: [Validators.required] }),
  });
  constructor() {
    this.sesion.recuperar().subscribe({
      next: () => this.ocupado.set(false),
      error: e => {
        this.ocupado.set(false);
        if (e.status !== 401) this.error.set('No se pudo verificar la sesión.');
      },
    });
  }
  entrar(): void {
    if (this.form.invalid || this.ocupado()) return;
    const { login, clave } = this.form.getRawValue();
    this.ocupado.set(true);
    this.error.set('');
    this.sesion.entrar(login,clave).subscribe({
      next: () => { this.form.controls.clave.reset(); this.ocupado.set(false); },
      error: () => {
        this.form.controls.clave.reset();
        this.error.set('Acceso no disponible. Verifica credenciales y conexión.');
        this.ocupado.set(false);
      },
    });
  }
  salir(): void {
    this.ocupado.set(true);
    this.sesion.salir().subscribe({
      next: () => this.ocupado.set(false),
      error: () => { this.ocupado.set(false); this.error.set('No se pudo cerrar la sesión.'); },
    });
  }
}
