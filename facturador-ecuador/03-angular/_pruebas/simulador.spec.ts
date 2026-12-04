import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test('simulador-ui: respuesta incierta, consulta y XML local', async ({ page }) => {
  await mkdir('capturas',{recursive:true});
  await page.goto('/');
  await page.getByLabel('Usuario',{exact:true}).fill('admin-demo');
  await page.getByLabel('Contraseña',{exact:true}).fill(process.env['FACTURADOR_ADMIN_PASSWORD']??'');
  await page.getByRole('button',{name:'Iniciar sesión'}).click();
  await page.getByRole('button',{name:'Comprobantes',exact:true}).click();
  await page.getByRole('button',{name:'Consultar 001-001-000000002'}).click();
  const laboratorio=page.getByRole('region',{name:'Laboratorio tributario'});
  await expect(laboratorio.getByLabel('Escenario de prueba')).toBeVisible();
  await laboratorio.getByLabel('Escenario de prueba').selectOption('RESPUESTA_PERDIDA');
  await laboratorio.getByRole('button',{name:'Procesar simulación'}).click();
  await expect(laboratorio).toContainText('Resultado simulado: INCIERTO');
  await page.setViewportSize({width:1440,height:900});
  await page.screenshot({path:'capturas/simulacion-incierta.png',fullPage:true});
  await laboratorio.getByRole('button',{name:'Recuperar respuesta simulada'}).click();
  await expect(laboratorio).toContainText('Resultado simulado: AUTORIZADO');
  const download=page.waitForEvent('download');
  await laboratorio.getByRole('link',{name:'Descargar XML de práctica'}).click();
  const archivo=await download;
  expect(archivo.suggestedFilename()).toMatch(/^factura-demo-\d+\.xml$/);
  await archivo.saveAs('capturas/factura-demo.xml');
  await page.setViewportSize({width:390,height:844});
  await expect.poll(()=>page.evaluate(()=>document.documentElement.scrollWidth<=innerWidth)).toBe(true);
  await page.screenshot({path:'capturas/simulacion-movil.png',fullPage:true});
});
