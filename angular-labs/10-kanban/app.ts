import { Component, computed, signal } from '@angular/core';
import { Estado, estados, iniciales, mover, Trabajo } from './tareas';

@Component({
  selector: 'app-root', standalone: true, templateUrl: './app.html', styleUrl: './app.css',
})
export class App {
  readonly estados = estados;
  readonly trabajos = signal<Trabajo[]>(iniciales);
  readonly lista = signal(false);
  readonly mensaje = signal('');
  readonly arrastrado = signal<string | null>(null);
  // computed agrupa las órdenes por estado cada vez que se mueve una tarjeta.
  readonly columnas = computed(() => estados.map(estado => ({
    estado, tarjetas: this.trabajos().filter(t => t.estado === estado),
  })));

  cambiar(id: string, estado: Estado): void {
    const trabajo = this.trabajos().find(t => t.id === id);
    if (!trabajo || trabajo.estado === estado) return;
    this.trabajos.update(lista => mover(lista, id, estado));
    this.mensaje.set(id + ' movida a ' + estado + '.');
  }
  iniciar(evento: DragEvent, id: string): void {
    this.arrastrado.set(id);
    evento.dataTransfer?.setData('text/plain', id);
  }
  soltar(evento: DragEvent, estado: Estado): void {
    evento.preventDefault();
    // El identificador local evita aceptar datos arrastrados desde otra aplicación.
    const id = this.arrastrado();
    if (id) this.cambiar(id, estado);
    this.arrastrado.set(null);
  }
  siguiente(t: Trabajo): void {
    const i = estados.indexOf(t.estado);
    if (i < estados.length - 1) this.cambiar(t.id, estados[i + 1]);
  }
  anterior(t: Trabajo): void {
    const i = estados.indexOf(t.estado);
    if (i > 0) this.cambiar(t.id, estados[i - 1]);
  }
}
