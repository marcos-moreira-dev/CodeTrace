# 05 — CRUD Roble

## Para qué sirve esta guía
Propone un orden recomendado para reconstruir el programa desde cero, no el orden en que se ejecuta. Trabaja sobre una copia de la referencia.

## Bottom-up
1. clientes.ts: modelo y regla de unicidad.
2. clientes.service.ts: estado e inyección.
3. app.ts: formulario y operaciones.
4. app.html: tabla, editor y confirmación.
5. app.css y styles.css: composición.
6. main.ts, index.html y configuración.

## Top-down
Diseña la tabla, los botones y el editor; identifica las operaciones del servicio.

## Híbrido
Alta, búsqueda, edición, eliminación y validación de correo.

## Ejecutar
Node 24.15+ de la serie 24. En esta carpeta: npm install, npm run build, npm test, npm start. Para capturas reales: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; no hay backend obligatorio. Todos los datos son ficticios.

## Reto
Añade una categoría de cliente y su filtro.
