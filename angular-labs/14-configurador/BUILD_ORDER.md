# 14 — Configurador Vector

## Para qué sirve esta guía
Propone un orden recomendado para reconstruir el programa desde cero, no el orden en que se ejecuta. Trabaja sobre una copia de la referencia.

## Bottom-up
1. componentes.ts: opciones y regla de plataforma.
2. app.ts: señales, compatibilidad y total.
3. app.html: selección y estados.
4. app.css y recurso SVG: composición.
5. main.ts, index.html y configuración.

## Top-down
Bosqueja los tres grupos y resumen; identifica las reglas derivadas.

## Híbrido
Selecciona CPU y placa, incorpora memoria y modo por etapas.

## Ejecutar
Node 24.15+ de la serie 24. En esta carpeta: npm install, npm run build, npm test, npm start. Para capturas reales: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; no hay backend obligatorio. Todos los datos son ficticios.

## Reto
Añade una regla de memoria compatible y casos de prueba.
