import {test,expect} from '@playwright/test';
import {mkdir} from 'node:fs/promises';
test('configuracion-ui: consulta y edición del emisor ficticio',async({page})=>{
  await mkdir('capturas',{recursive:true});
  await page.goto('/');
  await page.getByLabel('Usuario',{exact:true}).fill('admin-demo');
  await page.getByLabel('Contraseña',{exact:true}).fill(process.env['FACTURADOR_ADMIN_PASSWORD']??'');
  await page.getByRole('button',{name:'Iniciar sesión'}).click();
  await page.getByRole('button',{name:'Configuración',exact:true}).click();
  await expect(page.getByText('Transmisión real: Bloqueada')).toBeVisible();
  await page.getByLabel('Razón social ficticia').fill('Delta Informática de estudio');
  await page.getByRole('button',{name:'Guardar configuración'}).click();
  await expect(page.getByRole('status')).toContainText('guardada');
  await page.setViewportSize({width:1440,height:900});
  await page.screenshot({path:'capturas/configuracion-escritorio.png',fullPage:true});
  await page.setViewportSize({width:390,height:844});
  await expect.poll(()=>page.evaluate(()=>document.documentElement.scrollWidth<=innerWidth)).toBe(true);
  await page.screenshot({path:'capturas/configuracion-movil.png',fullPage:true});
});
