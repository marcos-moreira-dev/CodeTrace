import { describe, expect, it } from 'vitest';
import { especialidades, precioUSD } from '../catalogo';

describe('Catálogo de la pastelería', () => {
  it('contiene productos identificables con precio positivo', () => {
    expect(especialidades).toHaveLength(3);
    expect(new Set(especialidades.map(p => p.nombre)).size).toBe(3);
    expect(especialidades.every(p => p.precio > 0)).toBe(true);
  });
  it('muestra dos decimales', () => {
    expect(precioUSD(4)).toBe('$4.00');
  });
});
