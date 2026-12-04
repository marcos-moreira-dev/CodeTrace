import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test('interacciones y capturas adaptables', async ({ page }) => {
  const errors: string[] = [], external: string[] = [];
  page.on('pageerror', e => errors.push(e.message));
  page.on('request', r => { if (/^https?:/.test(r.url()) && !r.url().startsWith('http://127.0.0.1:4200/')) external.push(r.url()); });
  await mkdir('capturas', { recursive:true });
  await page.setViewportSize({width:1440,height:900});
  await page.goto('/');
  await expect(page.locator('h1')).toBeVisible();
  await page.screenshot({path:'capturas/escritorio.png',fullPage:true});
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
  await page.screenshot({path:'capturas/variante-pestanas.png',fullPage:true});
  await page.getByRole('button',{name:'Perfil',exact:true}).click();
  await page.getByRole('button',{name:'Restaurar valores'}).click();
  await page.getByRole('button',{name:'Guardar cambios'}).click();
  await page.getByRole('button',{name:'Lateral',exact:true}).click();
  for (const [width,height] of [[768,1024],[390,844]]) {
    await page.setViewportSize({width,height});
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({path:'capturas/movil.png',fullPage:true});
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
