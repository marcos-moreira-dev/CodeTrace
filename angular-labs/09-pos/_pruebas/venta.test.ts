import { expect, it } from 'vitest';
import { agregar, articulos, total } from '../venta';
it('acumula unidades de un artículo sin duplicar líneas', () => {
  const lista = agregar(agregar([], articulos[0]), articulos[0]);
  expect(lista).toHaveLength(1);
  expect(lista[0].cantidad).toBe(2);
  expect(total(lista)).toBe(360);
});
