import { Component, computed, signal } from '@angular/core';
import { FormGroup, FormControl, ReactiveFormsModule, Validators } from '@angular/forms';
import { Cita, dias, horas, iniciales, disponible } from './agenda';

@Component({
  selector: 'app-root', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './app.html', styleUrl: './app.css',
})
export class App {
  readonly dias = dias;
  readonly horas = horas;
  readonly citas = signal<Cita[]>(iniciales);
  readonly lista = signal(false);
  readonly mensaje = signal('');
  private siguiente = 4;
  readonly form = new FormGroup({
    dia: new FormControl(dias[0], { nonNullable: true, validators: [Validators.required] }),
    hora: new FormControl(horas[0], { nonNullable: true, validators: [Validators.required] }),
    nombre: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.pattern(/\S/)] }),
  });
  // computed deriva la agenda ordenada sin alterar los registros originales.
  readonly ordenadas = computed(() => [...this.citas()].sort((a, b) =>
    (a.dia + a.hora).localeCompare(b.dia + b.hora)
  ));
  ocupada(dia: string, hora: string): Cita | undefined {
    return this.citas().find(c => c.dia === dia && c.hora === hora);
  }
  elegir(dia: string, hora: string): void {
    this.form.patchValue({ dia, hora });
    this.mensaje.set('');
  }
  reservar(): void {
    this.form.markAllAsTouched();
    if (this.form.invalid) return;
    const datos = this.form.getRawValue();
    if (!disponible(this.citas(), datos.dia, datos.hora)) {
      this.mensaje.set('Ese horario ya está ocupado.');
      return;
    }
    this.citas.update(lista => [...lista, { ...datos, nombre: datos.nombre.trim(), id: this.siguiente++ }]);
    this.form.controls.nombre.reset();
    this.mensaje.set('Cita ficticia registrada.');
  }
  cancelar(id: number): void {
    this.citas.update(lista => lista.filter(c => c.id !== id));
    this.mensaje.set('Cita cancelada.');
  }
}
