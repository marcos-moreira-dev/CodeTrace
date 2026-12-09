# 09 — POS Grano

## Para qué sirve esta guía

Consulta primero DOMINIO.md y, cuando necesites referencias visuales, DISENO.md en el árbol de CodeTrace. Elige un recorrido para reconstruir el proyecto en una copia; no es el orden de ejecución del navegador.

## Preparación

Copia `package.json`, `package-lock.json`, `angular.json`, `tsconfig.json`, `vitest.config.ts` y `playwright.config.ts`. Conserva los recursos locales incluidos en el proyecto (imágenes, iconos, datos y otros archivos, según corresponda). Estos archivos de configuración y recursos se pueden copiar antes de comenzar; no es necesario mecanografiarlos.

## Bottom-up

1. `venta.ts` — Definir artículos, líneas, agregación y total en centavos.
2. `app.ts` — Gestionar venta y cierre ficticio.
3. `app.html` — Bosquejar selección rápida de productos y ticket.
4. `styles.css` — Preparar estilos globales y reglas de foco.
5. `app.css` — Componer y adaptar la interfaz.
6. `index.html` — Preparar el documento anfitrión.
7. `main.ts` — Arrancar Angular con los proveedores de la referencia.
8. `_pruebas/venta.test.ts` — Comprobar modelo o reglas.
9. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

## Top-down

1. `app.html` — Bosquejar selección rápida de productos y ticket. Identificar los datos y eventos necesarios.
2. `app.ts` — Bosquejar el contrato de la interfaz.
3. `venta.ts` — Definir artículos, líneas, agregación y total en centavos.
4. `app.ts` — Gestionar venta y cierre ficticio.
5. `app.html` — Completar enlaces, eventos y estados de la vista.
6. `styles.css` — Preparar estilos globales y reglas de foco.
7. `app.css` — Componer y adaptar la interfaz.
8. `index.html` — Preparar el documento anfitrión.
9. `main.ts` — Arrancar Angular con los proveedores de la referencia.
10. `_pruebas/venta.test.ts` — Comprobar modelo o reglas.
11. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

Los primeros bocetos pueden no compilar hasta completar las referencias.

## Híbrido

1. Agregar productos.
2. Agrupar unidades.
3. Quitar una unidad.
4. Cerrar venta.

## Comprobación

Comprobar agrupación, total y cierre de venta simulado; el ticket no es fiscal.

## Ejecutar

Con Node.js 24.15 o posterior de la serie 24 y npm, desde la carpeta del proyecto:

1. `npm ci` — instalar las dependencias según el lockfile.
2. `npm run build` — comprobar la compilación.
3. `npm test` — ejecutar pruebas unitarias.
4. `npm start` — abrir la aplicación local.

Para capturas y pruebas de navegador: `npx playwright install chromium` y `npm run test:browser`. La primera instalación requiere Internet. La aplicación usa recursos y datos locales, sin backend obligatorio.

## Reto

Agrega una categoría y una regla de cantidad máxima.
