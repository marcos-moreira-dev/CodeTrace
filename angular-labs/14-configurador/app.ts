import { Component, computed, signal } from '@angular/core';
import { compatibles, memorias, Opcion, placas, precioTotal, procesadores } from './componentes';

@Component({
  selector: 'app-root', standalone: true, templateUrl: './app.html', styleUrl: './app.css',
})
export class App {
  readonly procesadores = procesadores;
  readonly placas = placas;
  readonly memorias = memorias;
  readonly cpu = signal(procesadores[0]);
  readonly placa = signal(placas[0]);
  readonly memoria = signal(memorias[0]);
  readonly etapas = signal(false);
  readonly paso = signal(1);
  readonly mensaje = signal('');
  // computed deriva la compatibilidad de las dos opciones elegidas.
  readonly valido = computed(() => compatibles(this.cpu(), this.placa()));
  readonly total = computed(() => precioTotal(this.cpu(), this.placa(), this.memoria()));

  elegir(tipo: 'cpu' | 'placa' | 'memoria', opcion: Opcion): void {
    if (tipo === 'cpu') this.cpu.set(opcion);
    else if (tipo === 'placa') this.placa.set(opcion);
    else this.memoria.set(opcion);
    this.mensaje.set('');
  }
  cambiarModo(etapas: boolean): void { this.etapas.set(etapas); this.paso.set(1); }
  preparar(): void {
    if (this.valido()) this.mensaje.set('Configuración de demostración preparada.');
  }
}
