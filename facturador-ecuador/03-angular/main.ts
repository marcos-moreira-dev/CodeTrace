import { bootstrapApplication } from '@angular/platform-browser';
import { provideHttpClient } from '@angular/common/http';
import { App } from './app';

// provideHttpClient registra el cliente HTTP en el inyector de Angular.
bootstrapApplication(App, { providers: [provideHttpClient()] })
  .catch(error => console.error(error));
