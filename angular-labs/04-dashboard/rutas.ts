import { Routes } from '@angular/router';
import { Resumen } from './resumen';
import { Operaciones } from './operaciones';

// Cada ruta del panel selecciona un componente, no una página HTML independiente.
export const rutas: Routes = [
  { path: '', component: Resumen },
  { path: 'operaciones', component: Operaciones },
  { path: '**', redirectTo: '' },
];
