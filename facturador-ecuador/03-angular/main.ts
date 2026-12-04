import { bootstrapApplication } from '@angular/platform-browser';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { SesionApp } from './sesion-app';
import { protegerSesion } from './sesion.service';

// provideHttpClient registra el cliente HTTP en el inyector de Angular.
bootstrapApplication(SesionApp, { providers: [provideHttpClient(withInterceptors([protegerSesion]))] })
  .catch(error => console.error(error));
