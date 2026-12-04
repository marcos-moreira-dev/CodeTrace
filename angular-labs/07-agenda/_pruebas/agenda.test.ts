import { expect, it } from 'vitest';
import { disponible, dias, iniciales } from '../agenda';
it('rechaza colisiones y horarios fuera de la agenda', () => {
  expect(disponible(iniciales, dias[0], '10:00')).toBe(false);
  expect(disponible(iniciales, dias[0], '09:00')).toBe(true);
  expect(disponible(iniciales, dias[0], '03:00')).toBe(false);
});
