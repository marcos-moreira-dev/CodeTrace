# 05 — CRUD Roble

## Para qué sirve esta guía

Consulta primero DOMINIO.md y, cuando necesites referencias visuales, DISENO.md en el árbol de CodeTrace. Elige un recorrido para reconstruir el proyecto en una copia; no es el orden de ejecución del navegador.

## Preparación

Copia `package.json`, `package-lock.json`, `angular.json`, `tsconfig.json`, `vitest.config.ts` y `playwright.config.ts`. Conserva los recursos locales incluidos en el proyecto (imágenes, iconos, datos y otros archivos, según corresponda). Estos archivos de configuración y recursos se pueden copiar antes de comenzar; no es necesario mecanografiarlos.

## Bottom-up

1. `clientes.ts` — Definir el modelo y la regla de unicidad.
2. `clientes.service.ts` — Gestionar el estado y las operaciones.
3. `app.ts` — Conectar formulario y operaciones del servicio.
4. `app.html` — Bosquejar tabla, editor y confirmación.
5. `styles.css` — Preparar estilos globales y reglas de foco.
6. `app.css` — Componer y adaptar la interfaz.
7. `index.html` — Preparar el documento anfitrión.
8. `main.ts` — Arrancar Angular con los proveedores de la referencia.
9. `_pruebas/clientes.test.ts` — Comprobar modelo o reglas.
10. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

## Top-down

1. `app.html` — Bosquejar tabla, editor y confirmación. Identificar los datos y eventos necesarios.
2. `app.ts` — Bosquejar el contrato de la interfaz.
3. `clientes.ts` — Definir el modelo y la regla de unicidad.
4. `clientes.service.ts` — Gestionar el estado y las operaciones.
5. `app.ts` — Conectar formulario y operaciones del servicio.
6. `app.html` — Completar enlaces, eventos y estados de la vista.
7. `styles.css` — Preparar estilos globales y reglas de foco.
8. `app.css` — Componer y adaptar la interfaz.
9. `index.html` — Preparar el documento anfitrión.
10. `main.ts` — Arrancar Angular con los proveedores de la referencia.
11. `_pruebas/clientes.test.ts` — Comprobar modelo o reglas.
12. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

Los primeros bocetos pueden no compilar hasta completar las referencias.

## Híbrido

1. Implementar alta y búsqueda.
2. Agregar edición y eliminación.
3. Probar validación.

## Comprobación

Comprobar alta, búsqueda, edición, confirmación y rechazo de correo duplicado o inválido.

## Ejecutar

Con Node.js 24.15 o posterior de la serie 24 y npm, desde la carpeta del proyecto:

1. `npm ci` — instalar las dependencias según el lockfile.
2. `npm run build` — comprobar la compilación.
3. `npm test` — ejecutar pruebas unitarias.
4. `npm start` — abrir la aplicación local.

Para capturas y pruebas de navegador: `npx playwright install chromium` y `npm run test:browser`. La primera instalación requiere Internet. La aplicación usa recursos y datos locales, sin backend obligatorio.

## Reto

Añade una categoría de cliente y su filtro.
