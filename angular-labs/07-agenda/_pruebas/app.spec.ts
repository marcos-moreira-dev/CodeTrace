import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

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
  await page.screenshot({ path: 'capturas/escritorio.png', fullPage: true });
  await page.getByRole('button', { name: 'Elegir 2026-12-07 09:00' }).click();
  await page.getByLabel('Nombre ficticio').fill('Paciente demo');
  await page.getByRole('button', { name: 'Registrar cita' }).click();
  await expect(page.getByRole('status')).toContainText('registrada');
  await page.getByLabel('Nombre ficticio').fill('Otro paciente');
  await page.getByRole('button', { name: 'Registrar cita' }).click();
  await expect(page.getByRole('status')).toContainText('ocupado');
  await page.getByRole('button', { name: 'Listado', exact: true }).click();
  await expect(page.locator('.fila')).toHaveCount(4);
  await page.screenshot({ path: 'capturas/variante-listado.png', fullPage: true });
  await page.getByRole('button', { name: 'Cancelar cita de Paciente demo' }).click();
  await expect(page.locator('.fila')).toHaveCount(3);
  await page.getByRole('button', { name: 'Semana', exact: true }).click();
  for (const [width, height] of [[768, 1024], [390, 844]]) {
    await page.setViewportSize({ width, height });
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({ path: 'capturas/movil.png', fullPage: true });
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
