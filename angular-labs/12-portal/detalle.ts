import { Component, inject, signal } from '@angular/core';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { map, switchMap } from 'rxjs';
import { encontrar, Solicitud } from './solicitud';
import { SolicitudesService } from './solicitudes.service';

@Component({
  selector: 'app-detalle', standalone: true, imports: [RouterLink],
  templateUrl: './detalle.html', styleUrl: './detalle.css',
})
export class Detalle {
  readonly estado = signal<'cargando' | 'listo' | 'error'>('cargando');
  readonly solicitud = signal<Solicitud | undefined>(undefined);
  constructor() {
    const ruta = inject(ActivatedRoute);
    const servicio = inject(SolicitudesService);
    // switchMap cambia de petición cuando cambia el parámetro id de la ruta.
    ruta.paramMap.pipe(
      switchMap(params => {
        this.estado.set('cargando');
        return servicio.cargar().pipe(
          // Se proyecta la lista en la orden solicitada.
          // El parámetro no se usa para construir una URL externa.
          map(lista => encontrar(lista, params.get('id') ?? ''))
        );
      }),
      takeUntilDestroyed(),
    ).subscribe({
      next: solicitud => { this.solicitud.set(solicitud); this.estado.set('listo'); },
      error: () => this.estado.set('error'),
    });
  }
  descargar(s: Solicitud): void {
    const url = URL.createObjectURL(new Blob([s.documento], { type: 'text/plain;charset=utf-8' }));
    const enlace = document.createElement('a');
    enlace.href = url;
    enlace.download = s.id + '-demo.txt';
    enlace.click();
    setTimeout(() => URL.revokeObjectURL(url), 1000);
  }
}
