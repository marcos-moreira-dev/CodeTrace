// Contrato exclusivamente ficticio: no es autenticación de producción.
export function accesoValido(correo:string, clave:string):boolean {
  return correo.trim().toLowerCase() === 'demo@nexo.test' && clave === 'Demo2026!';
}
