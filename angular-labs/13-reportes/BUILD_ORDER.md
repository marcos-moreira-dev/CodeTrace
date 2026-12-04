# 13 — Reportes Delta

## Para qué sirve esta guía
El orden recomendado permite reconstruir la aplicación desde cero. No representa el orden de ejecución. Trabaja en una copia de las referencias de CodeTrace.

## Bottom-up
1. ventas.ts: datos, filtro por periodo y CSV.
2. app.ts: filtros reactivos y totales.
3. app.html: tabla, gráfico y errores.
4. app.css: rejilla de filtros y scroll local.
5. main.ts, index.html y configuración.

## Top-down
Bosqueja el reporte, define sus filtros y la salida de exportación.

## Híbrido
Muestra tabla, añade filtros, totales, gráfico y descarga.

## Ejecutar
Con Node 24.15+ de la serie 24, ejecuta npm install, npm run build, npm test y npm start desde esta carpeta. Para verificar y capturar la interfaz: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; los datos son ficticios y no requieren backend.

## Reto
Añade agrupación por sucursal y calcula el máximo dinámicamente.
