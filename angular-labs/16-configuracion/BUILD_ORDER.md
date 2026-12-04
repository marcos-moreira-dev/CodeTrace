# 16 — Configuración Nexo

## Para qué sirve esta guía
Reconstruye desde cero siguiendo un itinerario recomendado, no el orden de ejecución del navegador. Trabaja en una copia de la referencia.

## Bottom-up
1. preferencias.ts: modelo y lectura validada.
2. app.ts: formulario y persistencia.
3. app.html: secciones y controles.
4. app.css: navegación y densidad.
5. main.ts, index.html y configuración.

## Top-down
Bosqueja tres paneles y decide qué valores deben persistir.

## Híbrido
Empieza por perfil; añade avisos, apariencia y almacenamiento.

## Ejecutar
Node 24.15+ de la serie 24. Desde esta carpeta: npm install, npm run build, npm test, npm start. Para las capturas: npx playwright install chromium y npm run test:browser. La instalación inicial necesita Internet; la aplicación funciona localmente.

## Reto
Añade una preferencia de idioma y verifica que sobreviva al recargar.
