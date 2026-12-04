import { Component, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { accesoValido } from './auth-demo';

@Component({selector:'app-root',standalone:true,imports:[ReactiveFormsModule],templateUrl:'./app.html',styleUrl:'./app.css'})
export class App {
  // FormGroup reúne los campos del acceso de Nexo y sus validaciones.
  readonly acceso = new FormGroup({
    correo:new FormControl('',{nonNullable:true,validators:[Validators.required,Validators.email]}),
    clave:new FormControl('',{nonNullable:true,validators:[Validators.required,Validators.minLength(8)]})
  });
  readonly recuperarForm = new FormGroup({
    correo: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.email] }),
  });
  readonly recuperacion = this.recuperarForm.controls.correo;
  readonly visible=signal(false);
  readonly centrado=signal(false);
  readonly modo=signal<'acceso'|'recuperar'|'sesion'>('acceso');
  readonly mensaje=signal('');

  cambiar(modo:'acceso'|'recuperar'|'sesion'):void {
    this.modo.set(modo);
    this.mensaje.set('');
  }
  entrar():void {
    // markAllAsTouched permite mostrar errores aunque todavía no se haya escrito.
    this.acceso.markAllAsTouched();
    this.mensaje.set('');
    if(this.acceso.invalid) return;
    const {correo,clave}=this.acceso.getRawValue();
    if(accesoValido(correo,clave)){
      this.cambiar('sesion');
      this.acceso.reset();
      this.visible.set(false);
    } else this.mensaje.set('Las credenciales ficticias no coinciden.');
  }
  solicitar(evento: Event): void {
    evento.preventDefault();
    this.recuperacion.markAsTouched();
    this.mensaje.set(this.recuperacion.valid ? 'Solicitud simulada. No se envió ningún correo.' : 'Introduce un correo válido.');
  }
}
