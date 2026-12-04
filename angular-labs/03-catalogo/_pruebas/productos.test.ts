import { expect, it } from 'vitest';
import { buscar } from '../productos';
it('combina categoría, texto y disponibilidad', () => {
  expect(buscar('', 'Todas', false)).toHaveLength(4);
  expect(buscar('', 'Manuales', true).map(p => p.id)).toEqual(['H02']);
  expect(buscar('TALADRO', 'Todas', true)).toHaveLength(1);
  expect(buscar('inexistente', 'Todas', false)).toEqual([]);
});
