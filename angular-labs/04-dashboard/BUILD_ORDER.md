# 04 — Dashboard Horizonte

## Para qué sirve esta guía
El orden recomendado permite reconstruir la aplicación desde cero. No representa el orden de ejecución. Trabaja en una copia de las referencias de CodeTrace.

## Bottom-up
1. datos.ts: datos y agregación.
2. resumen.ts: indicadores y gráficos reactivos.
3. operaciones.ts: vista operativa.
4. rutas.ts: asignación de rutas.
5. app.ts, app.html y app.css: shell y navegación.
6. main.ts: provideRouter; index y configuración.

## Top-down
Dibuja el shell y las dos vistas; identifica qué ruta corresponde a cada tarea.

## Híbrido
Muestra una métrica, añade gráfico y filtros; conecta rutas al terminar.

## Ejecutar
Con Node 24.15+ de la serie 24, ejecuta npm install, npm run build, npm test y npm start desde esta carpeta. Para verificar y capturar la interfaz: npx playwright install chromium y npm run test:browser. La instalación inicial requiere Internet; los datos son ficticios y no requieren backend.

## Reto
Agrega una ruta de inventario con datos ficticios, conservando el shell.
