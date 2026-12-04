import {Component,signal} from '@angular/core';
import {ReactiveFormsModule,FormGroup,FormControl,Validators} from '@angular/forms';
import {inicial,leer,Preferencias} from './preferencias';
@Component({selector:'app-root',standalone:true,imports:[ReactiveFormsModule],templateUrl:'./app.html',styleUrl:'./app.css'})
export class App{
  readonly seccion=signal<'Perfil'|'Notificaciones'|'Apariencia'>('Perfil');
  readonly lateral=signal(true);
  readonly mensaje=signal('');
  // Un FormGroup conserva los ajustes aunque cambie la sección visible.
  readonly form=new FormGroup({
    nombre:new FormControl(inicial.nombre,{nonNullable:true,validators:[Validators.required]}),
    correo:new FormControl(inicial.correo,{nonNullable:true,validators:[Validators.required,Validators.email]}),
    avisos:new FormControl(inicial.avisos,{nonNullable:true}),
    resumen:new FormControl(inicial.resumen,{nonNullable:true}),
    densidad:new FormControl<Preferencias['densidad']>(inicial.densidad,{nonNullable:true})
  });
  constructor(){
    try{this.form.reset(leer(localStorage.getItem('codetrace-nexo-preferencias')));}
    catch{this.mensaje.set('Almacenamiento local no disponible.');}
  }
  guardar():void{
    this.form.markAllAsTouched();
    if(this.form.invalid){this.seccion.set('Perfil');this.mensaje.set('Revisa el perfil.');return;}
    try{
      localStorage.setItem('codetrace-nexo-preferencias',JSON.stringify(this.form.getRawValue()));
      this.mensaje.set('Preferencias guardadas en este navegador.');
    }catch{this.mensaje.set('No se pudieron guardar las preferencias.');}
  }
  restaurar():void{this.form.reset(inicial);this.mensaje.set('Valores iniciales preparados. Guarda para confirmarlos.');}
}
