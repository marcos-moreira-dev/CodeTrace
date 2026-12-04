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
  await expect(page.locator('tbody tr')).toHaveCount(4);
  await expect(page.locator('.resumen')).toContainText('$680.00');
  await page.getByLabel('Sucursal').selectOption('Norte');
  await page.getByLabel('Desde').fill('2026-11-02');
  await expect(page.locator('tbody tr')).toHaveCount(1);
  await expect(page.locator('.resumen')).toContainText('$300.00');
  const descarga = page.waitForEvent('download');
  await page.getByRole('button', { name: 'Exportar CSV' }).click();
  expect((await descarga).suggestedFilename()).toBe('reporte-demo.csv');
  await page.getByLabel('Hasta').fill('2026-11-01');
  await expect(page.getByRole('alert')).toBeVisible();
  await expect(page.getByRole('button', { name: 'Exportar CSV' })).toBeDisabled();
  await page.getByLabel('Hasta').fill('');
  await page.getByLabel('Desde').fill('');
  await page.getByLabel('Sucursal').selectOption('Todas');
  await page.getByRole('button', { name: 'Gráfico' }).click();
  await expect(page.locator('.fila-grafico')).toHaveCount(4);
  await page.screenshot({ path: 'capturas/variante-grafico.png', fullPage: true });
  await page.getByRole('button', { name: 'Tabla', exact: true }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({ path: 'capturas/movil.png', fullPage: true });
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
