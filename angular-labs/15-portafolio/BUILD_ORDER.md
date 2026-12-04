# 15 — Portafolio Meridiano

## Para qué sirve esta guía
Reconstruye desde cero siguiendo un itinerario recomendado, no el orden de ejecución del navegador. Trabaja en una copia de la referencia.

## Bottom-up
1. proyectos.ts: modelo, datos y filtro.
2. app.ts: estado, filtro y selección.
3. app.html: galería y detalle.
4. app.css y styles.css: grid y composición.
5. main.ts, index.html y configuración.

## Top-down
Bosqueja hero, galería y ficha; deriva el modelo de datos.

## Híbrido
Muestra tres casos, añade filtros, detalle y modo editorial.

## Ejecutar
Node 24.15+ de la serie 24. Desde esta carpeta: npm install, npm run build, npm test, npm start. Para las capturas: npx playwright install chromium y npm run test:browser. La instalación inicial necesita Internet; la aplicación funciona localmente.

## Reto
Añade una categoría sin duplicar tarjetas.
