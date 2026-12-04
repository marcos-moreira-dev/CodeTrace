import { expect, it } from 'vitest';
import { decimalValido, usd } from '../modelos';
it('valida texto decimal sin convertir importes a float para enviarlos', () => {
  expect(decimalValido('1.000001', 6)).toBe(true);
  expect(decimalValido('0.001', 2)).toBe(false);
  expect(decimalValido('-1', 2)).toBe(false);
  expect(usd(99.5)).toBe('$99.50');
});
