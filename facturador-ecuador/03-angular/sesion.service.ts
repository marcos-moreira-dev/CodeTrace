import { HttpClient, HttpInterceptorFn, HttpParams } from '@angular/common/http';
import { inject, Injectable, signal } from '@angular/core';
import { catchError, switchMap, tap, throwError } from 'rxjs';

export interface Usuario { login: string; rol: 'ADMIN' | 'FACTURADOR'; }
interface Csrf { token: string; header: string; }

@Injectable({ providedIn: 'root' })
export class SesionService {
  private readonly http = inject(HttpClient);
  readonly usuario = signal<Usuario | null>(null);
  readonly csrf = signal<Csrf | null>(null);

  private renovarToken() {
    return this.http.get<Csrf>('/api/sesion/csrf').pipe(tap(t => this.csrf.set(t)));
  }
  recuperar() {
    return this.renovarToken().pipe(
      switchMap(() => this.http.get<Usuario>('/api/sesion')),
      tap(u => this.usuario.set(u)),
    );
  }
  entrar(login: string, clave: string) {
    const datos = new HttpParams().set('username',login).set('password',clave);
    return this.renovarToken().pipe(
      switchMap(() => this.http.post<void>('/api/sesion/entrar',datos)),
      switchMap(() => this.recuperar()),
    );
  }
  salir() {
    return this.http.post<void>('/api/sesion/salir',null).pipe(
      tap(() => { this.usuario.set(null); this.csrf.set(null); }),
    );
  }
}

// El interceptor agrega el token solo a escrituras de nuestra API local.
export const protegerSesion: HttpInterceptorFn = (req,next) => {
  const sesion = inject(SesionService);
  const token = sesion.csrf();
  const local = req.url.startsWith('/api/');
  const escritura = !['GET','HEAD','OPTIONS'].includes(req.method);
  const protegida = local && escritura && token
    ? req.clone({ setHeaders: { [token.header]: token.token } }) : req;
  return next(protegida).pipe(catchError(e => {
    if (local && e.status === 401) sesion.usuario.set(null);
    return throwError(() => e);
  }));
};
