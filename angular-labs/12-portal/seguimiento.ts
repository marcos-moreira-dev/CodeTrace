import { Component, DestroyRef, inject, signal } from '@angular/core';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { RouterLink } from '@angular/router';
import { Solicitud } from './solicitud';
import { SolicitudesService } from './solicitudes.service';

@Component({
  selector: 'app-seguimiento', standalone: true, imports: [RouterLink],
  templateUrl: './seguimiento.html', styleUrl: './seguimiento.css',
})
export class Seguimiento {
  private readonly servicio = inject(SolicitudesService);
  private readonly destroyRef = inject(DestroyRef);
  readonly estado = signal<'cargando' | 'listo' | 'error'>('cargando');
  readonly registros = signal<Solicitud[]>([]);

  constructor() { this.cargar(); }

  cargar(): void {
    this.estado.set('cargando');
    // takeUntilDestroyed cancela la suscripción si el usuario abandona esta vista.
    this.servicio.cargar().pipe(takeUntilDestroyed(this.destroyRef)).subscribe({
      next: lista => { this.registros.set(lista); this.estado.set('listo'); },
      error: () => this.estado.set('error'),
    });
  }
}
