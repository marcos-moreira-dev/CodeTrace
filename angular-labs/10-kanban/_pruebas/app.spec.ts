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
  await page.getByRole('button', { name: 'Avanzar R01' }).click();
  await expect(page.getByRole('region', { name: 'En reparación' }).locator('[data-id="R01"]')).toHaveCount(1);
  await page.locator('[data-id="R02"]').dragTo(page.getByRole('region', { name: 'En reparación' }));
  await expect(page.getByRole('region', { name: 'En reparación' }).locator('[data-id="R02"]')).toHaveCount(1);
  await page.getByRole('button', { name: 'Retroceder R01' }).click();
  await expect(page.getByRole('region', { name: 'Recibido' }).locator('[data-id="R01"]')).toHaveCount(1);
  await page.getByRole('button', { name: 'Listado agrupado' }).click();
  await expect(page.locator('.tablero')).toHaveClass(/agrupado/);
  await page.screenshot({ path: 'capturas/variante-listado.png', fullPage: true });
  await page.getByRole('button', { name: 'Tablero', exact: true }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({ path: 'capturas/movil.png', fullPage: true });
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
