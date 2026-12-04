# 09 — POS Grano

## Para qué sirve esta guía
Propone un orden de reconstrucción desde cero, no el orden de ejecución. Trabaja sobre una copia de las referencias de CodeTrace.

## Bottom-up
1. venta.ts: artículos, líneas y total.
2. app.ts: estado de venta y cierre ficticio.
3. app.html: selección rápida y ticket.
4. app.css: botones táctiles y variante compacta.
5. main.ts, index.html y configuración.

## Top-down
Diseña teclado de productos y ticket; determina acciones de caja.

## Híbrido
Agrega productos, agrupa unidades, quita una unidad y cierra venta.

## Ejecutar
Con Node.js 24.15+ de la serie 24, en esta carpeta: npm install, npm run build, npm test, npm start. Para capturas: npx playwright install chromium y npm run test:browser. La primera instalación requiere Internet; la aplicación funciona localmente. Los datos son ficticios.

## Reto
Agrega una categoría y una regla de cantidad máxima.
