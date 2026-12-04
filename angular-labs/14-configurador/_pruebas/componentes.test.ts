import { expect, it } from 'vitest';
import { compatibles, memorias, placas, precioTotal, procesadores } from '../componentes';
it('evalúa la regla simplificada y el precio', () => {
  expect(compatibles(procesadores[0], placas[0])).toBe(true);
  expect(compatibles(procesadores[0], placas[1])).toBe(false);
  expect(precioTotal(procesadores[0], placas[0], memorias[0])).toBe(415);
});
