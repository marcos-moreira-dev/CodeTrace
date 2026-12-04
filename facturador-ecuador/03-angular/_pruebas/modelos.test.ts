import { expect, it } from 'vitest';
import { decimalValido, usd } from '../modelos';
it('valida texto decimal sin convertir importes a float para enviarlos', () => {
  expect(decimalValido('1.000001', 6)).toBe(true);
  expect(decimalValido('0.001', 2)).toBe(false);
  expect(decimalValido('-1', 2)).toBe(false);
  expect(usd('99.50')).toBe('$99.50');
  expect(usd('9007199254740993.01')).toBe('$9,007,199,254,740,993.01');
  expect(usd('25.000001')).toBe('$25.000001');
});
