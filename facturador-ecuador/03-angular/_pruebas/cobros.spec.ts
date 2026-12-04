import { test, expect } from '@playwright/test';
import { mkdir } from 'node:fs/promises';

test('cobros-ui: pago parcial, saldo y monitor', async ({ page }) => {
  await mkdir('capturas',{recursive:true});
  await page.goto('/');
  await page.getByLabel('Usuario',{exact:true}).fill('operador-demo');
  await page.getByLabel('Contraseña',{exact:true}).fill(process.env['FACTURADOR_OPERADOR_PASSWORD']??'');
  await page.getByRole('button',{name:'Iniciar sesión'}).click();
  await page.getByRole('button',{name:'Comprobantes',exact:true}).click();
  // Factura 2: autorizada por el escenario de respuesta perdida en simulador-ui.
  await page.getByRole('button',{name:'Consultar 001-001-000000002'}).click();
  const cobros=page.getByRole('region',{name:'Cobros de la factura'});
  await expect(cobros.getByLabel('Importe recibido ($)')).toBeVisible();
  await cobros.getByLabel('Importe recibido ($)').fill('10.00');
  await cobros.getByRole('button',{name:'Registrar cobro'}).click();
  await expect(cobros).toContainText('$39.50');
  await expect(cobros).toContainText('PARCIAL');
  await page.setViewportSize({width:1440,height:900});
  await page.screenshot({path:'capturas/cobros-escritorio.png',fullPage:true});
  await page.setViewportSize({width:390,height:844});
  await expect.poll(()=>page.evaluate(()=>document.documentElement.scrollWidth<=innerWidth)).toBe(true);
  await page.screenshot({path:'capturas/cobros-movil.png',fullPage:true});
  await page.getByRole('button',{name:'Monitor',exact:true}).click();
  await expect(page.getByRole('heading',{name:'Estado de los comprobantes'})).toBeVisible();
  await page.screenshot({path:'capturas/monitor-movil.png',fullPage:true});
  await page.setViewportSize({width:1440,height:900});
  await page.screenshot({path:'capturas/monitor-escritorio.png',fullPage:true});
  await page.getByLabel('Fecha del documento').fill('2025-01-01');
  await page.getByRole('button',{name:'Consultar indicadores'}).click();
  await expect(page.getByText('Resultados para 2025-01-01')).toBeVisible();
  await expect(page.locator('.metricas').first().locator('strong')).toHaveText(['0','0','0','0']);
});
