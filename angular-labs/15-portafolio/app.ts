import {Component,computed,signal} from '@angular/core';
import {filtrar,Proyecto} from './proyectos';
@Component({selector:'app-root',standalone:true,templateUrl:'./app.html',styleUrl:'./app.css'})
export class App {
  readonly categoria=signal('Todos');
  readonly editorial=signal(false);
  readonly seleccionado=signal<Proyecto|null>(null);
  // computed deriva los casos visibles del filtro del portafolio.
  readonly visibles=computed(()=>filtrar(this.categoria()));
  elegir(categoria:string):void{this.categoria.set(categoria);this.seleccionado.set(null);}
}
