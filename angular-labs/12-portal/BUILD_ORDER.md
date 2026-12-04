# 12 — Portal Mesa Técnica

## Para qué sirve esta guía
Propone un orden de reconstrucción desde cero, no el orden de ejecución. Trabaja sobre una copia de las referencias de CodeTrace.

## Bottom-up
1. solicitud.ts y recursos/solicitudes.json: contrato y datos.
2. solicitudes.service.ts: HttpClient y Observable.
3. seguimiento.ts, html y css: estados de petición.
4. detalle.ts, html y css: parámetro, historial y descarga.
5. historial.ts, rutas.ts: navegación.
6. app.ts, app.html y app.css: shell; main.ts: proveedores.

## Top-down
Dibuja el listado, el detalle y los estados de error; define el contrato JSON.

## Híbrido
Carga JSON local, muestra registros, incorpora rutas y recuperación ante error.

## Ejecutar
Con Node.js 24.15+ de la serie 24, en esta carpeta: npm install, npm run build, npm test, npm start. Para capturas: npx playwright install chromium y npm run test:browser. La primera instalación requiere Internet; la aplicación funciona localmente. Los datos son ficticios.

## Reto
Agrega una pantalla de estado vacío y verifica el comportamiento con JSON [].
