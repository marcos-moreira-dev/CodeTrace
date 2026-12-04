import { bootstrapApplication } from '@angular/platform-browser';
import { provideRouter } from '@angular/router';
import { App } from './app';
import { rutas } from './rutas';

// provideRouter registra los servicios de navegación en la aplicación standalone.
bootstrapApplication(App, { providers: [provideRouter(rutas)] })
  .catch(error => console.error(error));
