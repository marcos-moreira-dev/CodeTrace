import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test('flujo principal y composición adaptable', async ({ page }) => {
  const errors: string[] = [];
  const external: string[] = [];
  page.on('pageerror', e => errors.push(e.message));
  page.on('request', r => {
    if (/^https?:/.test(r.url()) && !r.url().startsWith('http://127.0.0.1:4200/')) external.push(r.url());
  });
  await mkdir('capturas', { recursive: true });
  await page.setViewportSize({ width: 1440, height: 900 });
  await page.goto('/');
  await expect(page.locator('h1')).toBeVisible();
  await page.screenshot({ path: 'capturas/escritorio.png', fullPage: true });
  await expect(page.locator('.producto')).toHaveCount(4);
  await page.getByLabel('Categoría').selectOption('Manuales');
  await page.getByLabel('Solo disponibles').check();
  await expect(page.locator('.producto')).toHaveCount(1);
  await page.getByRole('button', { name: 'Ver Martillo de acero' }).click();
  await expect(page.locator('.detalle')).toContainText('H02');
  await page.getByRole('button', { name: 'Cerrar ficha' }).click();
  await page.getByLabel('Buscar producto').fill('inexistente');
  await expect(page.getByText('No se encontraron productos.', { exact: false })).toBeVisible();
  await page.getByRole('button', { name: 'Limpiar filtros' }).click();
  await page.getByRole('button', { name: 'Listado', exact: true }).click();
  await expect(page.locator('.productos')).toHaveClass(/listado/);
  await page.screenshot({ path: 'capturas/variante-listado.png', fullPage: true });
  await page.getByRole('button', { name: 'Cuadrícula' }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({ path: 'capturas/movil.png', fullPage: true });
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
