export interface Especialidad {
  nombre: string;
  descripcion: string;
  precio: number;
  imagen: string;
}

export const especialidades: Especialidad[] = [
  { nombre: 'Tarta de frutos rojos', descripcion: 'Bizcocho de vainilla, crema suave y fruta.', precio: 24, imagen: 'recursos/tarta.svg' },
  { nombre: 'Croissant de almendra', descripcion: 'Hojaldre dorado y relleno de almendra.', precio: 4, imagen: 'recursos/croissant.svg' },
  { nombre: 'Caja de celebración', descripcion: 'Seis dulces para compartir.', precio: 16, imagen: 'recursos/caja.svg' },
];

// Formatea precios de referencia; no calcula impuestos ni procesa pagos.
export function precioUSD(precio: number): string {
  return '$' + precio.toFixed(2);
}
