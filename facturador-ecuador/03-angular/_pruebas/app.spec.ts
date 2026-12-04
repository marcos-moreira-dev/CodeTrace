import { test, expect, type Page } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

async function capturar(page: Page, path: string) {
  await page.evaluate(async () => {
    await document.fonts.ready;
    await new Promise<void>(resolve => requestAnimationFrame(() => resolve()));
    await new Promise<void>(resolve => requestAnimationFrame(() => resolve()));
  });
  const height = await page.evaluate(() => Math.max(innerHeight, document.documentElement.scrollHeight));
  const png = await page.screenshot({ path, fullPage: true, animations: 'disabled' });
  expect(png.readUInt32BE(20)).toBeGreaterThanOrEqual(height);
}

test('Angular utiliza el backend real y conserva borradores', async ({ page }) => {
  const errors: string[] = [];
  page.on('pageerror', e => errors.push(e.message));
  await mkdir('capturas', { recursive: true });
  await page.setViewportSize({ width: 1440, height: 900 });
  await page.goto('/');
  await expect(page.getByLabel('Concepto 1')).toBeVisible();
  await page.getByLabel('Concepto 1').selectOption({ label: 'Teclado USB · $25.00' });
  await page.getByLabel('Cantidad 1').fill('2');
  await page.getByLabel('Descuento 1 ($)').fill('5');
  await page.getByRole('button', { name: 'Añadir detalle' }).click();
  await page.getByLabel('Concepto 2').selectOption({ label: 'Mantenimiento de ejemplo · $50.00' });
  await page.getByRole('button', { name: 'Calcular vista previa' }).click();
  await expect(page.locator('.total').last()).toHaveText('$99.50');
  await capturar(page, 'capturas/escritorio.png');
  await page.getByRole('button', { name: 'Guardar borrador' }).click();
  await expect(page.getByRole('status')).toContainText('versión 0');
  const id = await page.getByLabel('Recuperar borrador por ID').inputValue();
  expect(Number(id)).toBeGreaterThan(0);
  await page.reload();
  await page.getByLabel('Recuperar borrador por ID').fill(id);
  await page.getByRole('button', { name: 'Cargar', exact: true }).click();
  await expect(page.locator('.total').last()).toHaveText('$99.50');
  await page.getByLabel('Cantidad 1').fill('3');
  await expect(page.locator('.total')).toHaveCount(0);
  await page.getByRole('button', { name: 'Guardar borrador' }).click();
  await expect(page.getByRole('status')).toContainText('versión 1');
  await expect(page.locator('.total').last()).toHaveText('$127.00');
  await capturar(page, 'capturas/borrador-guardado.png');
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await capturar(page, 'capturas/movil.png');
  expect(errors).toEqual([]);
});
