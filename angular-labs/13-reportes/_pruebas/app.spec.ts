import { test, expect, type Page } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

// Wait for layout and paint after responsive changes, not an arbitrary delay.
async function capturar(page: Page, path: string): Promise<void> {
  await page.evaluate(async () => {
    await document.fonts.ready;
    const frame = () => new Promise<void>(resolve => requestAnimationFrame(() => resolve()));
    await frame();
    await frame();
    // Let Chromium paint content below the initial viewport as well.
    window.scrollTo({ top: document.documentElement.scrollHeight, behavior: 'instant' });
    await frame();
    await frame();
    window.scrollTo({ top: 0, behavior: 'instant' });
    await frame();
    await frame();
  });
  const expected = await page.evaluate(() => Math.max(innerHeight, document.documentElement.scrollHeight));
  const png = await page.screenshot({ path, fullPage: true, animations: 'disabled' });
  // PNG IHDR stores width and height as big-endian integers.
  expect(png.readUInt32BE(20)).toBeGreaterThanOrEqual(expected);
}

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
  await capturar(page, 'capturas/escritorio.png');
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
  await capturar(page, 'capturas/variante-grafico.png');
  await page.getByRole('button', { name: 'Tabla', exact: true }).click();
  await expect(page.locator('tbody tr')).toHaveCount(4);
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await capturar(page, 'capturas/movil.png');
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
