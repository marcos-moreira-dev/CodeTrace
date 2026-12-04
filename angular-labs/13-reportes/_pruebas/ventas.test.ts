import { expect, it } from 'vitest';
import { csv, filtrar } from '../ventas';
it('filtra el periodo inclusivamente y exporta las filas elegidas', () => {
  const lista = filtrar('Norte', '2026-11-02', '2026-11-05');
  expect(lista).toHaveLength(1);
  expect(csv(lista)).toBe('fecha,sucursal,unidades,importe\n2026-11-05,Norte,12,300.00');
  expect(filtrar('Sur', '2026-11-09', '')).toEqual([]);
});
