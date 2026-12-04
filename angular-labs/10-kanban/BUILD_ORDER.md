# 10 — Kanban Mesa Técnica

## Para qué sirve esta guía
Propone un orden de reconstrucción desde cero, no el orden de ejecución. Trabaja sobre una copia de las referencias de CodeTrace.

## Bottom-up
1. tareas.ts: estados, órdenes y transición.
2. app.ts: agrupación reactiva, eventos nativos y movimiento.
3. app.html: columnas, tarjetas y botones alternativos.
4. app.css: tablero y listado agrupado.
5. main.ts, index.html y configuración.

## Top-down
Dibuja las columnas y el recorrido de una orden; define estados posibles.

## Híbrido
Muestra tarjetas; añade movimiento por botones y luego drag/drop.

## Ejecutar
Con Node.js 24.15+ de la serie 24, en esta carpeta: npm install, npm run build, npm test, npm start. Para capturas: npx playwright install chromium y npm run test:browser. La primera instalación requiere Internet; la aplicación funciona localmente. Los datos son ficticios.

## Reto
Añade un estado En espera de repuesto y revisa las transiciones.
