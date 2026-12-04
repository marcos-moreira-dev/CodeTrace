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

test('interacciones y capturas adaptables', async ({ page }) => {
  const errors: string[] = [], external: string[] = [];
  page.on('pageerror', e => errors.push(e.message));
  page.on('request', r => { if (/^https?:/.test(r.url()) && !r.url().startsWith('http://127.0.0.1:4200/')) external.push(r.url()); });
  await mkdir('capturas', { recursive:true });
  await page.setViewportSize({width:1440,height:900});
  await page.goto('/');
  await expect(page.locator('h1')).toBeVisible();
  await capturar(page, 'capturas/escritorio.png');
  await page.getByLabel('Nombre visible').fill('');
  await page.getByRole('button',{name:'Guardar cambios'}).click();
  await expect(page.getByText('Introduce un nombre.')).toBeVisible();
  await page.getByLabel('Nombre visible').fill('Operador de práctica');
  await page.getByRole('button',{name:'Notificaciones',exact:true}).click();
  await page.getByLabel('Avisos operativos').uncheck();
  await page.getByRole('button',{name:'Apariencia',exact:true}).click();
  await page.getByLabel('Densidad').selectOption('compacta');
  await expect(page.locator('.muestra')).toHaveClass(/compacta/);
  await page.getByRole('button',{name:'Guardar cambios'}).click();
  await expect(page.getByRole('status')).toContainText('guardadas');
  await page.reload();
  await expect(page.getByLabel('Nombre visible')).toHaveValue('Operador de práctica');
  await page.getByRole('button',{name:'Notificaciones',exact:true}).click();
  await expect(page.getByLabel('Avisos operativos')).not.toBeChecked();
  await page.getByRole('button',{name:'Pestañas',exact:true}).click();
  await expect(page.locator('.shell')).toHaveClass(/horizontal/);
  await capturar(page, 'capturas/variante-pestanas.png');
  await page.getByRole('button',{name:'Perfil',exact:true}).click();
  await page.getByRole('button',{name:'Restaurar valores'}).click();
  await page.getByRole('button',{name:'Guardar cambios'}).click();
  await page.getByRole('button',{name:'Lateral',exact:true}).click();
  for (const [width,height] of [[768,1024],[390,844]]) {
    await page.setViewportSize({width,height});
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await capturar(page, 'capturas/movil.png');
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
