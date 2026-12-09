# 11 — Maestro-detalle Horizonte

## Para qué sirve esta guía

Consulta primero DOMINIO.md y, cuando necesites referencias visuales, DISENO.md en el árbol de CodeTrace. Elige un recorrido para reconstruir el proyecto en una copia; no es el orden de ejecución del navegador.

## Preparación

Copia `package.json`, `package-lock.json`, `angular.json`, `tsconfig.json`, `vitest.config.ts` y `playwright.config.ts`. Conserva los recursos locales incluidos en el proyecto (imágenes, iconos, datos y otros archivos, según corresponda). Estos archivos de configuración y recursos se pueden copiar antes de comenzar; no es necesario mecanografiarlos.

## Bottom-up

1. `ordenes.ts` — Definir orden y actualización inmutable.
2. `detalle.ts` — Definir input requerido y outputs de cambio y cierre.
3. `detalle.html` — Presentar la ficha y acciones.
4. `detalle.css` — Dar estilo a la ficha.
5. `app.ts` — Gestionar signal de registros, selección y eventos emitidos por el hijo.
6. `app.html` — Bosquejar listado y ficha, con selección en el padre.
7. `styles.css` — Preparar estilos globales y reglas de foco.
8. `app.css` — Componer y adaptar la interfaz.
9. `index.html` — Preparar el documento anfitrión.
10. `main.ts` — Arrancar Angular con los proveedores de la referencia.
11. `_pruebas/ordenes.test.ts` — Comprobar modelo o reglas.
12. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

## Top-down

1. `app.html` — Bosquejar listado y ficha, con selección en el padre. Identificar los datos y eventos necesarios.
2. `app.ts` — Bosquejar el contrato de la interfaz.
3. `ordenes.ts` — Definir orden y actualización inmutable.
4. `detalle.ts` — Definir input requerido y outputs de cambio y cierre.
5. `detalle.html` — Presentar la ficha y acciones.
6. `detalle.css` — Dar estilo a la ficha.
7. `app.ts` — Gestionar signal de registros, selección y eventos emitidos por el hijo.
8. `app.html` — Completar enlaces, eventos y estados de la vista.
9. `styles.css` — Preparar estilos globales y reglas de foco.
10. `app.css` — Componer y adaptar la interfaz.
11. `index.html` — Preparar el documento anfitrión.
12. `main.ts` — Arrancar Angular con los proveedores de la referencia.
13. `_pruebas/ordenes.test.ts` — Comprobar modelo o reglas.
14. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

Los primeros bocetos pueden no compilar hasta completar las referencias.

## Híbrido

1. Seleccionar una orden.
2. Conectar el hijo.
3. Añadir cambios de estado y variante de detalle.

## Comprobación

Comprobar que el padre conserva el estado y que el hijo comunica intenciones.

## Ejecutar

Con Node.js 24.15 o posterior de la serie 24 y npm, desde la carpeta del proyecto:

1. `npm ci` — instalar las dependencias según el lockfile.
2. `npm run build` — comprobar la compilación.
3. `npm test` — ejecutar pruebas unitarias.
4. `npm start` — abrir la aplicación local.

Para capturas y pruebas de navegador: `npx playwright install chromium` y `npm run test:browser`. La primera instalación requiere Internet. La aplicación usa recursos y datos locales, sin backend obligatorio.

## Reto

Agrega otro estado y conserva la actualización en el padre.
