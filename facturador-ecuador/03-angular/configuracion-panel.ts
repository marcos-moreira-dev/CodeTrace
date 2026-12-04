import { Component, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';

interface Configuracion {
  emisor: { identificacion: string; razonSocial: string; direccion: string; ambiente: string; };
  series: { establecimiento: string; punto: string; tipo: string; siguiente: number; }[];
  tarifas: { categoria: string; codigo: string; porcentaje: string; desde: string; hasta: string | null; }[];
  fichaReferencia: string;
  transmisionRealHabilitada: boolean;
}
@Component({
  selector: 'app-configuracion', standalone: true, imports: [ReactiveFormsModule],
  templateUrl: './configuracion-panel.html', styleUrl: './configuracion-panel.css',
})
export class ConfiguracionPanel {
  private readonly http=inject(HttpClient);
  readonly datos=signal<Configuracion | null>(null);
  readonly ocupado=signal(false);
  readonly error=signal('');
  readonly mensaje=signal('');
  readonly form=new FormGroup({
    razonSocial:new FormControl('',{nonNullable:true,validators:[Validators.required,Validators.maxLength(120)]}),
    direccion:new FormControl('',{nonNullable:true,validators:[Validators.required,Validators.maxLength(200)]}),
  });
  constructor(){this.cargar();}
  cargar():void {
    this.ocupado.set(true);this.error.set('');
    this.http.get<Configuracion>('/api/configuracion').subscribe({
      next:d=>this.mostrar(d),error:()=>this.fallar(),
    });
  }
  guardar():void {
    if(this.ocupado()||this.form.invalid||!this.datos()) return;
    this.ocupado.set(true);this.error.set('');this.mensaje.set('');
    this.http.put<Configuracion>('/api/configuracion/emisor',this.form.getRawValue()).subscribe({
      next:d=>{this.mostrar(d);this.mensaje.set('Configuración de práctica guardada.');},
      error:()=>this.fallar(),
    });
  }
  private mostrar(d:Configuracion):void {
    this.datos.set(d);
    this.form.reset({razonSocial:d.emisor.razonSocial,direccion:d.emisor.direccion});
    this.ocupado.set(false);
  }
  private fallar():void {
    this.error.set('No se pudo completar la operación. Revisa los datos o la conexión.');
    this.ocupado.set(false);
  }
}
