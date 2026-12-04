import { expect, it } from 'vitest';
import { cambiarCantidad, productos, total } from '../productos';
it('acumula cantidades y elimina líneas al llegar a cero', () => {
  let lista = cambiarCantidad([], productos[0], 2);
  expect(total(lista)).toBe(4800);
  lista = cambiarCantidad(lista, productos[0], -2);
  expect(lista).toEqual([]);
});
