import { test, expect, type Page } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test.beforeEach(async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Usuario', { exact: true }).fill('admin-demo');
  await page.getByLabel('Contraseña', { exact: true }).fill(process.env['FACTURADOR_ADMIN_PASSWORD'] ?? '');
  await page.getByRole('button', { name: 'Iniciar sesión' }).click();
  await expect(page.getByRole('button', { name: 'Cerrar sesión' })).toBeVisible();
});

async function captura(page: Page, path: string): Promise<void> {
  await page.evaluate(async () => {
    await document.fonts.ready;
    await new Promise<void>(r => requestAnimationFrame(() => r()));
    await new Promise<void>(r => requestAnimationFrame(() => r()));
  });
  const altura = await page.evaluate(() => Math.max(innerHeight,document.documentElement.scrollHeight));
  const png = await page.screenshot({ path, fullPage: true, animations: 'disabled' });
  expect(png.readUInt32BE(20)).toBeGreaterThanOrEqual(altura);
}

test('emision-ui: confirma y consulta un comprobante persistido', async ({ page }) => {
  await mkdir('capturas', { recursive: true });
  await page.setViewportSize({ width: 1440, height: 900 });
  await page.goto('/');
  await expect(page.getByLabel('Concepto 1')).toBeVisible();
  await page.getByLabel('Concepto 1').selectOption({ label: 'Teclado USB · $25.00' });
  await page.getByRole('button', { name: 'Guardar borrador' }).click();
  await expect(page.getByRole('button', { name: 'Emitir en simulación' })).toBeDisabled();
  await page.getByLabel('Revisé el borrador.', { exact: false }).check();
  await page.getByRole('button', { name: 'Emitir en simulación' }).click();
  await expect(page.getByRole('status')).toContainText('001-001-000000005');
  await expect(page.getByText('EMISIÓN LOCAL · NO AUTORIZADA POR EL SRI')).toBeVisible();
  await captura(page, 'capturas/emision-escritorio.png');
  await page.getByRole('button', { name: 'Consultar historial' }).click();
  await page.getByRole('button', { name: 'Consultar 001-001-000000005' }).click();
  await expect(page.getByRole('article', { name: 'Detalle histórico' })).toContainText('$27.50');
  await captura(page, 'capturas/historial-escritorio.png');
  await page.setViewportSize({ width: 390, height: 844 });
  await expect.poll(() => page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  await captura(page, 'capturas/historial-movil.png');
});
