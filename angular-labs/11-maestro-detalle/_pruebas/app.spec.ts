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
  await page.getByRole('button', { name: 'OL-105', exact: false }).click();
  await expect(page.locator('app-detalle h2')).toHaveText('OL-105');
  await page.getByRole('button', { name: 'Lista', exact: true }).click();
  await expect(page.getByRole('button', { name: 'OL-105', exact: false })).toContainText('Lista');
  await page.getByRole('button', { name: 'Pantalla de detalle' }).click();
  await expect(page.locator('.lista')).toBeHidden();
  await page.screenshot({ path: 'capturas/variante-detalle.png', fullPage: true });
  await page.getByRole('button', { name: 'Cerrar detalle' }).click();
  await expect(page.locator('.lista')).toBeVisible();
  await page.getByRole('button', { name: 'OL-104', exact: false }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({ path: 'capturas/movil.png', fullPage: true });
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
