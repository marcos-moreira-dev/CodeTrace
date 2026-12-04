import { expect, it } from 'vitest';
import { correoDuplicado, iniciales } from '../clientes';
it('detecta duplicados excepto el propio registro', () => {
  expect(correoDuplicado(iniciales, ' DELTA@example.test ', null)).toBe(true);
  expect(correoDuplicado(iniciales, 'delta@example.test', 1)).toBe(false);
});
