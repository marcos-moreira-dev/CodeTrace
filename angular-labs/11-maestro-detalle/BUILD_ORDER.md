# 11 — Maestro-detalle Horizonte

## Para qué sirve esta guía
El orden recomendado permite reconstruir la aplicación desde cero. No representa el orden de ejecución. Trabaja en una copia de las referencias de CodeTrace.

## Bottom-up
1. ordenes.ts: modelo y actualización inmutable.
2. detalle.ts, detalle.html, detalle.css: componente hijo con input/output.
3. app.ts: signal de registros y selección derivada.
4. app.html y app.css: listado y ficha.
5. main.ts, index.html y configuración.

## Top-down
Bosqueja los paneles y el contrato entre lista y ficha antes de escribir el estado.

## Híbrido
Selecciona una orden; añade cambios de estado y variante de detalle.

## Ejecutar
Con Node 24.15+ de la serie 24, ejecuta npm install, npm run build, npm test y npm start desde esta carpeta. Para verificar y capturar la interfaz: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; los datos son ficticios y no requieren backend.

## Reto
Agrega otro estado y conserva la actualización en el padre.
