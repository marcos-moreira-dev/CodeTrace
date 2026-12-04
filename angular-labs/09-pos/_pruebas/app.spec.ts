import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test('flujo principal y capturas adaptables', async ({ page }) => {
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
  await page.getByRole('button', { name: 'Bebidas', exact: true }).click();
  await expect(page.locator('.producto')).toHaveCount(3);
  await page.getByRole('button', { name: 'Añadir Espresso' }).click();
  await page.getByRole('button', { name: 'Añadir Espresso' }).click();
  await expect(page.locator('.total')).toContainText('$3.60');
  await page.getByRole('button', { name: 'Quitar Espresso' }).click();
  await expect(page.locator('.total')).toContainText('$1.80');
  await page.getByRole('button', { name: 'Tarjeta', exact: true }).click();
  await page.getByRole('button', { name: 'Compacto', exact: true }).click();
  await expect(page.locator('main')).toHaveClass(/compacto/);
  await page.screenshot({ path: 'capturas/variante-compacta.png', fullPage: true });
  await page.getByRole('button', { name: 'Cerrar venta simulada' }).click();
  await expect(page.getByRole('status')).toContainText('$1.80');
  await expect(page.getByRole('button', { name: 'Cerrar venta simulada' })).toBeDisabled();
  await page.getByRole('button', { name: 'Táctil', exact: true }).click();
  await page.getByRole('button', { name: 'Todas', exact: true }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({ path: 'capturas/movil.png', fullPage: true });
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
