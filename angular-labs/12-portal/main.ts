import { bootstrapApplication } from '@angular/platform-browser';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { App } from './app';
import { rutas } from './rutas';

// Se registran el router y HttpClient en el inyector de la aplicación.
bootstrapApplication(App, { providers: [provideRouter(rutas), provideHttpClient()] })
  .catch(error => console.error(error));
