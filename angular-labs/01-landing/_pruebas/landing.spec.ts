import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test('landing, variantes y capturas reales adaptables', async ({ page }) => {
  const errors: string[] = [];
  const external: string[] = [];
  page.on('pageerror', error => errors.push(error.message));
  page.on('request', request => {
    if (/^https?:/.test(request.url()) && !request.url().startsWith('http://127.0.0.1:4200/')) {
      external.push(request.url());
    }
  });
  await mkdir('capturas', { recursive: true });
  await page.setViewportSize({ width: 1440, height: 900 });
  await page.goto('/');
  await expect(page.getByRole('heading', { level: 1 })).toContainText('momentos');
  await expect(page.locator('.tarjeta')).toHaveCount(3);
  for (const image of await page.locator('img').all()) {
    await expect.poll(() => image.evaluate((img: HTMLImageElement) => img.complete && img.naturalWidth > 0)).toBe(true);
  }
  await page.screenshot({ path: 'capturas/escritorio.png', fullPage: true, animations: 'disabled' });
  await page.getByRole('button', { name: 'Centrada' }).click();
  await expect(page.locator('.hero')).toHaveClass(/centrada/);
  await page.evaluate(() => window.scrollTo({ top: 0, behavior: 'instant' }));
  await page.screenshot({ path: 'capturas/variante-centrada.png', fullPage: true, animations: 'disabled' });
  await page.getByRole('button', { name: 'Servicios', exact: true }).click();
  await expect(page.getByRole('heading', { level: 1 })).toContainText('celebración');
  await page.getByRole('button', { name: 'Dividida' }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    await page.evaluate(() => window.scrollTo({ top: 0, behavior: 'instant' }));
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.getByRole('button', { name: 'Menú' }).click();
  await expect(page.getByRole('navigation')).toBeVisible();
  await page.getByRole('navigation').getByText('Especialidades').click();
  await expect(page.getByRole('navigation')).toBeHidden();
  await page.evaluate(() => window.scrollTo({ top: 0, behavior: 'instant' }));
  await page.screenshot({ path: 'capturas/movil.png', fullPage: true, animations: 'disabled' });
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
