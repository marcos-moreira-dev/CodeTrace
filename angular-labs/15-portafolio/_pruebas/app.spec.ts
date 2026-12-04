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
  await page.getByRole('button',{name:'Web',exact:true}).click();
  await expect(page.locator('.proyecto')).toHaveCount(1);
  await page.getByRole('button',{name:'Leer caso: Almendra'}).click();
  await expect(page.locator('.detalle')).toContainText('composición adaptable');
  await page.getByRole('button',{name:'Cerrar detalle'}).click();
  await expect(page.locator('.detalle')).toHaveCount(0);
  await page.getByRole('button',{name:'Todos',exact:true}).click();
  await page.getByRole('button',{name:'Editorial',exact:true}).click();
  await expect(page.locator('.galeria')).toHaveClass(/editorial/);
  await page.screenshot({path:'capturas/variante-editorial.png',fullPage:true});
  await page.getByRole('button',{name:'Galería',exact:true}).click();
  for (const [width,height] of [[768,1024],[390,844]]) {
    await page.setViewportSize({width,height});
    expect(await page.evaluate(() => document.documentElement.scrollWidth <= innerWidth)).toBe(true);
  }
  await page.screenshot({path:'capturas/movil.png',fullPage:true});
  expect(errors).toEqual([]);
  expect(external).toEqual([]);
});
