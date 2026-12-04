import { expect, it } from 'vitest';
import { actualizar, ordenes } from '../ordenes';
it('actualiza solo la orden elegida sin mutar la referencia inicial', () => {
  const siguiente = actualizar(ordenes, 'OL-104', 'Lista');
  expect(siguiente[0].estado).toBe('Lista');
  expect(ordenes[0].estado).toBe('Recibida');
  expect(siguiente[1]).toEqual(ordenes[1]);
});
