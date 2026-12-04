import { expect, it } from 'vitest';
import { resumen, sucursales } from '../datos';
it('resume las sucursales sin duplicar órdenes', () => {
  expect(resumen(sucursales)).toEqual({ ordenes: 105, pendientes: 18, entregadas: 87 });
  expect(resumen([])).toEqual({ ordenes: 0, pendientes: 0, entregadas: 0 });
});
