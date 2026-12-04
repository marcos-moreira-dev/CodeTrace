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

test('operaciones y capturas adaptables', async ({ page }) => {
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
  await expect(page.locator('.total > strong')).toHaveText('$47.00');
  await page.getByRole('button', { name: 'Añadir concepto' }).click();
  await page.getByLabel('Concepto 3', { exact: true }).fill('Revisión');
  await page.getByLabel('Cantidad 3').fill('2');
  await page.getByLabel('Precio 3').fill('10');
  await expect(page.locator('.total > strong')).toHaveText('$67.00');
  await page.getByRole('button', { name: 'Preparar cotización' }).click();
  await expect(page.getByRole('status')).toContainText('$67.00');
  await page.getByRole('button', { name: 'Quitar concepto 3' }).click();
  await expect(page.locator('.total > strong')).toHaveText('$47.00');
  await page.getByRole('button', { name: 'Por etapas' }).click();
  await page.getByRole('button', { name: 'Siguiente' }).click();
  await expect(page.getByText('Paso 2 de 2')).toBeVisible();
  await capturar(page, 'capturas/variante-etapas.png');
  await page.getByRole('button', { name: 'Una pantalla' }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await capturar(page, 'capturas/movil.png');
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
