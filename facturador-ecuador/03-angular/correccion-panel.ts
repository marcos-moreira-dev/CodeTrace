import { Component, effect, inject, input, output, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormControl, ReactiveFormsModule } from '@angular/forms';
import { SesionService } from './sesion.service';
import { usd } from './modelos';

interface Nota {
  id: number; facturaId: number; numero: string; fecha: string;
  motivo: string; total: string; ambiente: string;
}
interface Solicitud { motivo: string; claveSolicitud: string; }

@Component({
  selector: 'app-correccion', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './correccion-panel.html', styleUrl: './cobros-panel.css',
})
export class CorreccionPanel {
  private readonly http = inject(HttpClient);
  readonly sesion = inject(SesionService);
  readonly facturaId = input.required<number>();
  readonly estado = input.required<string>();
  readonly estadoSri = input.required<string>();
  readonly actualizado = output<void>();
  readonly nota = signal<Nota | null>(null);
  readonly motivo = new FormControl('',{nonNullable:true});
  readonly confirmar = new FormControl(false,{nonNullable:true});
  readonly ocupado = signal(false);
  readonly error = signal('');
  readonly pendiente = signal<Solicitud | null>(null);
  readonly usd = usd;
  constructor() {
    effect(() => {
      const id=this.facturaId();
      if (this.estado()==='RECTIFICADO') this.consultar(id);
    });
  }
  consultar(id=this.facturaId()): void {
    this.http.get<Nota>('/api/correcciones/'+id).subscribe({
      next:n=>{ if(id===this.facturaId()) this.nota.set(n); },
      error:()=>this.error.set('No se pudo recuperar la corrección local.'),
    });
  }
  corregir(): void {
    if (this.ocupado()) return;
    let s=this.pendiente();
    if (!s) {
      const motivo=this.motivo.value.trim();
      if (!motivo || motivo.length>250 || !this.confirmar.value) {
        this.error.set('Indica el motivo y confirma la corrección total.');
        return;
      }
      s={motivo,claveSolicitud:crypto.randomUUID()};
      this.pendiente.set(s);
    }
    this.ocupado.set(true);
    this.error.set('');
    this.http.post<Nota>('/api/correcciones/'+this.facturaId(),s).subscribe({
      next:n=>{
        this.nota.set(n);this.pendiente.set(null);this.ocupado.set(false);
        this.actualizado.emit();
      },
      error:e=>{
        this.ocupado.set(false);
        if([400,409].includes(e.status)) this.pendiente.set(null);
        this.error.set(e.error?.mensaje??'Resultado no confirmado; reintenta la misma corrección.');
      },
    });
  }
}
