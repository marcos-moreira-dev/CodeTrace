import { expect, it } from 'vitest';
import { encontrar, Solicitud } from '../solicitud';
it('busca por id sin confundir una orden inexistente', () => {
  const lista: Solicitud[] = [{ id: 'S-1', equipo: 'PC', fecha: '2026-11-01', estado: 'Recibido', historial: [], documento: '' }];
  expect(encontrar(lista, 'S-1')?.equipo).toBe('PC');
  expect(encontrar(lista, 'S-2')).toBeUndefined();
});
