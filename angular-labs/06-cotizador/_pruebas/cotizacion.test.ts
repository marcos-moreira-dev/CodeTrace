import { expect, it } from 'vitest';
import { totalCentavos, usd } from '../cotizacion';
it('redondea a centavos por concepto', () => {
  expect(totalCentavos([{ nombre: 'A', cantidad: 3, precio: 0.1 }, { nombre: 'B', cantidad: 1, precio: 12.5 }])).toBe(1280);
  expect(usd(1280)).toBe('$12.80');
});
