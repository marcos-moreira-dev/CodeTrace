import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test('seguridad-ui: acceso y menú del facturador', async ({ page }) => {
  await mkdir('capturas',{recursive:true});
  await page.goto('/');
  await page.setViewportSize({width:1440,height:900});
  await expect(page.getByRole('heading',{name:'Acceso al facturador'})).toBeVisible();
  await page.screenshot({path:'capturas/acceso-escritorio.png',fullPage:true});
  await page.setViewportSize({width:390,height:844});
  await page.screenshot({path:'capturas/acceso-movil.png',fullPage:true});
  await page.getByLabel('Usuario',{exact:true}).fill('operador-demo');
  await page.getByLabel('Contraseña',{exact:true}).fill(process.env['FACTURADOR_OPERADOR_PASSWORD']??'');
  await page.getByRole('button',{name:'Iniciar sesión'}).click();
  await expect(page.getByRole('button',{name:'Cerrar sesión'})).toBeVisible();
  await expect(page.getByRole('button',{name:'Clientes',exact:true})).toHaveCount(0);
  await expect(page.getByRole('button',{name:'Productos y servicios',exact:true})).toHaveCount(0);
  await expect(page.getByLabel('Concepto 1')).toBeVisible();
  await page.getByRole('button',{name:'Cerrar sesión'}).click();
  await expect(page.getByRole('heading',{name:'Acceso al facturador'})).toBeVisible();
});
