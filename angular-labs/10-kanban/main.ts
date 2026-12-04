import { bootstrapApplication } from '@angular/platform-browser';
import { App } from './app';

// Angular inicia un componente standalone como raíz del sitio.
bootstrapApplication(App).catch(error => console.error(error));
