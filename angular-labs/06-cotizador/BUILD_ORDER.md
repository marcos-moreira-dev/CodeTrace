# 06 — Cotizador Motor Norte

## Para qué sirve esta guía
Propone un orden recomendado para reconstruir el programa desde cero, no el orden en que se ejecuta. Trabaja sobre una copia de la referencia.

## Bottom-up
1. cotizacion.ts: cálculo y formato monetario.
2. app.ts: FormArray y FormGroup.
3. app.html: filas dinámicas y pasos.
4. app.css: formulario, resumen y adaptación.
5. main.ts, index.html y configuración.

## Top-down
Diseña primero la cotización de taller y sus conceptos; identifica el modelo repetido.

## Híbrido
Crea una fila, calcula el total, añade filas y el modo por etapas.

## Ejecutar
Node 24.15+ de la serie 24. En esta carpeta: npm install, npm run build, npm test, npm start. Para capturas reales: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; no hay backend obligatorio. Todos los datos son ficticios.

## Reto
Añade descuento fijo validado en centavos.
