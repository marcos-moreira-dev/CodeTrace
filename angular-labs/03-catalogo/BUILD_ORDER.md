# 03 — Catálogo Roble

## Para qué sirve esta guía
El orden recomendado permite reconstruir la aplicación desde cero. No representa el orden de ejecución. Trabaja en una copia de las referencias de CodeTrace.

## Bottom-up
1. productos.ts: tipos y combinación de filtros.
2. app.ts: signals y computed.
3. app.html: formulario de filtros y tarjetas.
4. app.css: rail, grid y listado.
5. main.ts, index.html y configuración; copiar SVG.

## Top-down
Bosqueja filtros y tarjetas; deriva los datos de producto.

## Híbrido
Muestra el catálogo, incorpora búsqueda, filtros, ficha y variante de listado.

## Ejecutar
Con Node 24.15+ de la serie 24, ejecuta npm install, npm run build, npm test y npm start desde esta carpeta. Para verificar y capturar la interfaz: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; los datos son ficticios y no requieren backend.

## Reto
Añade un filtro de precio máximo y comprueba el estado vacío.
