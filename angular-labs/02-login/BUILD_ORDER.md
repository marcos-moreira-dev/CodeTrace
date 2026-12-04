# 02 — Login Nexo

## Para qué sirve esta guía
Reconstruye desde cero siguiendo un itinerario recomendado, no el orden de ejecución del navegador. Trabaja en una copia de la referencia.

## Bottom-up
1. auth-demo.ts: contrato de acceso ficticio.
2. app.ts: modelo reactivo y estados.
3. app.html: formulario y recuperación.
4. styles.css y app.css: proporciones y estados.
5. main.ts, index.html y configuración.

## Top-down
Bosqueja formulario, recuperación y confirmación; identifica eventos y campos.

## Híbrido
Valida correo y clave; añade acceso local y recuperación.

## Ejecutar
Node 24.15+ de la serie 24. Desde esta carpeta: npm install, npm run build, npm test, npm start. Para las capturas: npx playwright install chromium y npm run test:browser. La instalación inicial necesita Internet; la aplicación funciona localmente.

## Reto
Añade un indicador de longitud sin almacenar credenciales.

La recuperación tiene un solo campo y usa la validación HTML nativa a través de una referencia de plantilla; el login conserva su FormGroup. Compara ambas estrategias. No se envían correos.
