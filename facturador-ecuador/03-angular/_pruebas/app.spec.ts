import { test, expect, type Page } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test.beforeEach(async ({ page }) => {
  await page.goto('/');
  await page.getByLabel('Usuario', { exact: true }).fill('admin-demo');
  await page.getByLabel('Contraseña', { exact: true }).fill(process.env['FACTURADOR_ADMIN_PASSWORD'] ?? '');
  await page.getByRole('button', { name: 'Iniciar sesión' }).click();
  await expect(page.getByRole('button', { name: 'Cerrar sesión' })).toBeVisible();
});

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

test('pantallas de datos maestros con altas y bajas lógicas reales', async ({ page }) => {
  await mkdir('capturas', { recursive: true });
  await page.setViewportSize({ width: 1440, height: 900 });
  await page.goto('/');
  await page.getByRole('button', { name: 'Clientes', exact: true }).click();
  await expect(page.getByText('CLIENTE-A', { exact: true })).toBeVisible();
  await page.getByRole('button', { name: 'Nuevo cliente' }).click();
  await page.getByLabel('Identificación ficticia').fill('CLIENTE-UI');
  await page.getByLabel('Nombre ficticio').fill('Cliente de interfaz');
  await page.getByRole('button', { name: 'Guardar cliente' }).click();
  await expect(page.getByText('CLIENTE-UI', { exact: true })).toBeVisible();
  await capturar(page, 'capturas/clientes-escritorio.png');
  await page.getByRole('button', { name: 'Editar CLIENTE-UI' }).click();
  await page.getByLabel('Cliente activo').uncheck();
  await page.getByRole('button', { name: 'Guardar cliente' }).click();
  await expect(page.locator('tr').filter({ hasText: 'CLIENTE-UI' })).toContainText('Inactivo');
  await page.setViewportSize({ width: 390, height: 844 });
  await capturar(page, 'capturas/clientes-movil.png');
  expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);

  await page.setViewportSize({ width: 1440, height: 900 });
  await page.getByRole('button', { name: 'Productos y servicios', exact: true }).click();
  await page.getByRole('button', { name: 'Nuevo producto' }).click();
  await page.getByLabel('Código', { exact: true }).fill('UI-CABLE');
  await page.getByLabel('Descripción', { exact: true }).fill('Cable de interfaz');
  await page.getByLabel('Precio unitario ($)').fill('3.000001');
  await page.getByRole('button', { name: 'Guardar producto' }).click();
  await expect(page.locator('tr').filter({ hasText: 'UI-CABLE' })).toContainText('$3.000001');
  await capturar(page, 'capturas/productos-escritorio.png');
  await page.getByRole('button', { name: 'Editar UI-CABLE' }).click();
  await page.getByLabel('Producto activo').uncheck();
  await page.getByRole('button', { name: 'Guardar producto' }).click();
  await expect(page.locator('tr').filter({ hasText: 'UI-CABLE' })).toContainText('Inactivo');
  await page.setViewportSize({ width: 390, height: 844 });
  await capturar(page, 'capturas/productos-movil.png');
  expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  await page.getByRole('button', { name: 'Nueva factura', exact: true }).click();
  await expect(page.getByLabel('Concepto 1')).toBeVisible();
  await expect(page.getByRole('option', { name: /Cable de interfaz/ })).toHaveCount(0);
});
