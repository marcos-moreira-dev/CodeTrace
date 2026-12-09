# 01 — Landing comercial: Almendra

## Para qué sirve esta guía

Consulta primero DOMINIO.md y, cuando necesites referencias visuales, DISENO.md en el árbol de CodeTrace. Elige un recorrido para reconstruir el proyecto en una copia; no es el orden de ejecución del navegador.

## Preparación

Copia `package.json`, `package-lock.json`, `angular.json`, `tsconfig.json`, `vitest.config.ts` y `playwright.config.ts`. Conserva los recursos locales incluidos en el proyecto (imágenes, iconos, datos y otros archivos, según corresponda). Estos archivos de configuración y recursos se pueden copiar antes de comenzar; no es necesario mecanografiarlos.

## Bottom-up

1. `catalogo.ts` — Definir servicios, datos ficticios y formato de precios.
2. `app.ts` — Gestionar variantes y menú móvil.
3. `app.html` — Componer cabecera, hero, tarjetas, servicios y pie.
4. `styles.css` — Preparar estilos globales y reglas de foco.
5. `app.css` — Componer y adaptar la interfaz.
6. `index.html` — Preparar el documento anfitrión.
7. `main.ts` — Arrancar Angular con los proveedores de la referencia.
8. `_pruebas/catalogo.test.ts` — Comprobar modelo o reglas.
9. `_pruebas/landing.spec.ts` — Comprobar la interacción en navegador.

## Top-down

1. `app.html` — Componer cabecera, hero, tarjetas, servicios y pie. Identificar los datos y eventos necesarios.
2. `app.ts` — Bosquejar el contrato de la interfaz.
3. `catalogo.ts` — Definir servicios, datos ficticios y formato de precios.
4. `app.ts` — Gestionar variantes y menú móvil.
5. `app.html` — Completar enlaces, eventos y estados de la vista.
6. `styles.css` — Preparar estilos globales y reglas de foco.
7. `app.css` — Componer y adaptar la interfaz.
8. `index.html` — Preparar el documento anfitrión.
9. `main.ts` — Arrancar Angular con los proveedores de la referencia.
10. `_pruebas/catalogo.test.ts` — Comprobar modelo o reglas.
11. `_pruebas/landing.spec.ts` — Comprobar la interacción en navegador.

Los primeros bocetos pueden no compilar hasta completar las referencias.

## Híbrido

1. Mostrar cabecera y hero.
2. Incorporar tarjetas con @for.
3. Añadir variantes y menú móvil.

## Comprobación

Comprobar variantes, navegación móvil y una especialidad añadida a los datos sin cambiar la plantilla.

## Ejecutar

Con Node.js 24.15 o posterior de la serie 24 y npm, desde la carpeta del proyecto:

1. `npm ci` — instalar las dependencias según el lockfile.
2. `npm run build` — comprobar la compilación.
3. `npm test` — ejecutar pruebas unitarias.
4. `npm start` — abrir la aplicación local.

Para capturas y pruebas de navegador: `npx playwright install chromium` y `npm run test:browser`. La primera instalación requiere Internet. La aplicación usa recursos y datos locales, sin backend obligatorio.

## Reto

Cambia la proporción del hero a 60/40 y compara con la variante centrada. Añade una especialidad sin modificar el HTML. Revisa el diseño a 1440, 768 y 390 px.
