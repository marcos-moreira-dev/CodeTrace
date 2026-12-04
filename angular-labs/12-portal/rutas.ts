import { Routes } from '@angular/router';
import { Seguimiento } from './seguimiento';
import { Detalle } from './detalle';
import { Historial } from './historial';

// :id representa un segmento variable, por ejemplo /solicitud/S-201.
export const rutas: Routes = [
  { path: '', component: Seguimiento },
  { path: 'solicitud/:id', component: Detalle },
  { path: 'historial', component: Historial },
  { path: '**', redirectTo: '' },
];
