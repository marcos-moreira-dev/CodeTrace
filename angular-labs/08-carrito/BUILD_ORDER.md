# 08 — Pedidos Almendra

## Para qué sirve esta guía
Propone un orden de reconstrucción desde cero, no el orden de ejecución. Trabaja sobre una copia de las referencias de CodeTrace.

## Bottom-up
1. productos.ts: productos, cantidades y centavos.
2. carrito.service.ts: estado y derivados.
3. app.ts: formulario de pedido.
4. app.html y app.css: tarjetas, resumen y estados.
5. main.ts, index.html, configuración e ilustraciones.

## Top-down
Bosqueja tienda, carrito y confirmación; define qué datos comparten.

## Híbrido
Añade un producto, modifica cantidad, calcula importe y confirma.

## Ejecutar
Con Node.js 24.15+ de la serie 24, en esta carpeta: npm install, npm run build, npm test, npm start. Para capturas: npx playwright install chromium y npm run test:browser. La primera instalación requiere Internet; la aplicación funciona localmente. Los datos son ficticios.

## Reto
Agrega una regla de pedido mínimo y su prueba.
