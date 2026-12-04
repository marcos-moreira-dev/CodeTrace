# 07 — Agenda Clara

## Para qué sirve esta guía
Propone un orden recomendado para reconstruir el programa desde cero, no el orden en que se ejecuta. Trabaja sobre una copia de la referencia.

## Bottom-up
1. agenda.ts: horarios y regla de colisión.
2. app.ts: estado, formulario y citas ordenadas.
3. app.html: calendario/listado y formulario.
4. app.css: matriz y área de reserva.
5. main.ts, index.html y configuración.

## Top-down
Dibuja la semana, la ficha de reserva y el listado.

## Híbrido
Presenta horarios, selecciona uno, registra una cita y rechaza colisiones.

## Ejecutar
Node 24.15+ de la serie 24. En esta carpeta: npm install, npm run build, npm test, npm start. Para capturas reales: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; no hay backend obligatorio. Todos los datos son ficticios.

## Reto
Añade un segundo profesional y controla colisiones por profesional.
