import { expect, it } from 'vitest';
import { iniciales, mover } from '../tareas';
it('mueve una sola orden sin mutar el original', () => {
  const lista = mover(iniciales, 'R01', 'En reparación');
  expect(lista[0].estado).toBe('En reparación');
  expect(iniciales[0].estado).toBe('Recibido');
  expect(lista[1]).toEqual(iniciales[1]);
});
