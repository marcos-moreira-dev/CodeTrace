# 04 — Dashboard Horizonte

## Para qué sirve esta guía

Consulta primero DOMINIO.md y, cuando necesites referencias visuales, DISENO.md en el árbol de CodeTrace. Elige un recorrido para reconstruir el proyecto en una copia; no es el orden de ejecución del navegador.

## Preparación

Copia `package.json`, `package-lock.json`, `angular.json`, `tsconfig.json`, `vitest.config.ts` y `playwright.config.ts`. Conserva los recursos locales incluidos en el proyecto (imágenes, iconos, datos y otros archivos, según corresponda). Estos archivos de configuración y recursos se pueden copiar antes de comenzar; no es necesario mecanografiarlos.

## Bottom-up

1. `datos.ts` — Definir datos de sucursales y agregación.
2. `resumen.ts` — Presentar indicadores, gráfico y filtro.
3. `operaciones.ts` — Construir la vista operativa.
4. `rutas.ts` — Asignar componentes a rutas.
5. `app.ts` — Componer el shell con RouterOutlet y enlaces; las vistas gestionan sus propios datos.
6. `app.html` — Bosquejar el shell y la navegación de resumen y operaciones.
7. `styles.css` — Preparar estilos globales y reglas de foco.
8. `app.css` — Componer y adaptar la interfaz.
9. `index.html` — Preparar el documento anfitrión.
10. `main.ts` — Arrancar Angular con los proveedores de la referencia.
11. `_pruebas/datos.test.ts` — Comprobar modelo o reglas.
12. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

## Top-down

1. `app.html` — Bosquejar el shell y la navegación de resumen y operaciones. Identificar los datos y eventos necesarios.
2. `app.ts` — Bosquejar el contrato de la interfaz.
3. `datos.ts` — Definir datos de sucursales y agregación.
4. `resumen.ts` — Presentar indicadores, gráfico y filtro.
5. `operaciones.ts` — Construir la vista operativa.
6. `rutas.ts` — Asignar componentes a rutas.
7. `app.ts` — Componer el shell con RouterOutlet y enlaces; las vistas gestionan sus propios datos.
8. `app.html` — Completar enlaces, eventos y estados de la vista.
9. `styles.css` — Preparar estilos globales y reglas de foco.
10. `app.css` — Componer y adaptar la interfaz.
11. `index.html` — Preparar el documento anfitrión.
12. `main.ts` — Arrancar Angular con los proveedores de la referencia.
13. `_pruebas/datos.test.ts` — Comprobar modelo o reglas.
14. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

Los primeros bocetos pueden no compilar hasta completar las referencias.

## Híbrido

1. Mostrar una métrica y el gráfico.
2. Conectar filtro.
3. Añadir operaciones y navegación.

## Comprobación

Comprobar totales y filtro por sucursal, navegación entre vistas y retorno al resumen.

## Ejecutar

Con Node.js 24.15 o posterior de la serie 24 y npm, desde la carpeta del proyecto:

1. `npm ci` — instalar las dependencias según el lockfile.
2. `npm run build` — comprobar la compilación.
3. `npm test` — ejecutar pruebas unitarias.
4. `npm start` — abrir la aplicación local.

Para capturas y pruebas de navegador: `npx playwright install chromium` y `npm run test:browser`. La primera instalación requiere Internet. La aplicación usa recursos y datos locales, sin backend obligatorio.

## Reto

Agrega una ruta de inventario con datos ficticios, conservando el shell.
