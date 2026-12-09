# 12 — Portal Mesa Técnica

## Para qué sirve esta guía

Consulta primero DOMINIO.md y, cuando necesites referencias visuales, DISENO.md en el árbol de CodeTrace. Elige un recorrido para reconstruir el proyecto en una copia; no es el orden de ejecución del navegador.

## Preparación

Copia `package.json`, `package-lock.json`, `angular.json`, `tsconfig.json`, `vitest.config.ts` y `playwright.config.ts`. Conserva los recursos locales incluidos en el proyecto (imágenes, iconos, datos y otros archivos, según corresponda). Estos archivos de configuración y recursos se pueden copiar antes de comenzar; no es necesario mecanografiarlos.

## Bottom-up

1. `solicitud.ts` — Definir el contrato y la búsqueda por identificador.
2. `recursos/solicitudes.json` — Preparar los datos locales de prueba.
3. `solicitudes.service.ts` — Cargar el JSON con HttpClient y Observable.
4. `seguimiento.ts` — Implementar el listado y estados de petición.
5. `seguimiento.html` — Presentar lista y estados.
6. `seguimiento.css` — Componer la vista.
7. `detalle.ts` — Resolver parámetro id, cargar datos y descargar constancia.
8. `detalle.html` — Presentar el detalle y el historial de la solicitud.
9. `detalle.css` — Componer el detalle.
10. `historial.ts` — Crear la vista informativa independiente.
11. `rutas.ts` — Conectar seguimiento, detalle e historial.
12. `app.ts` — Componer el shell con enlaces y RouterOutlet.
13. `app.html` — Bosquejar navegación, listado, detalle y estados de petición.
14. `styles.css` — Preparar estilos globales y reglas de foco.
15. `app.css` — Componer y adaptar la interfaz.
16. `index.html` — Preparar el documento anfitrión.
17. `main.ts` — Arrancar Angular con los proveedores de la referencia.
18. `_pruebas/solicitud.test.ts` — Comprobar modelo o reglas.
19. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

## Top-down

1. `app.html` — Bosquejar navegación, listado, detalle y estados de petición. Identificar los datos y eventos necesarios.
2. `app.ts` — Bosquejar el contrato de la interfaz.
3. `solicitud.ts` — Definir el contrato y la búsqueda por identificador.
4. `recursos/solicitudes.json` — Preparar los datos locales de prueba.
5. `solicitudes.service.ts` — Cargar el JSON con HttpClient y Observable.
6. `seguimiento.ts` — Implementar el listado y estados de petición.
7. `seguimiento.html` — Presentar lista y estados.
8. `seguimiento.css` — Componer la vista.
9. `detalle.ts` — Resolver parámetro id, cargar datos y descargar constancia.
10. `detalle.html` — Presentar el detalle y el historial de la solicitud.
11. `detalle.css` — Componer el detalle.
12. `historial.ts` — Crear la vista informativa independiente.
13. `rutas.ts` — Conectar seguimiento, detalle e historial.
14. `app.ts` — Componer el shell con enlaces y RouterOutlet.
15. `app.html` — Completar enlaces, eventos y estados de la vista.
16. `styles.css` — Preparar estilos globales y reglas de foco.
17. `app.css` — Componer y adaptar la interfaz.
18. `index.html` — Preparar el documento anfitrión.
19. `main.ts` — Arrancar Angular con los proveedores de la referencia.
20. `_pruebas/solicitud.test.ts` — Comprobar modelo o reglas.
21. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

Los primeros bocetos pueden no compilar hasta completar las referencias.

## Híbrido

1. Cargar JSON local.
2. Mostrar listado.
3. Conectar ruta de detalle.
4. Añadir descarga y estado de error.

## Comprobación

Abrir una solicitud por id y comprobar estados de carga y error y descarga ficticia. Historial es una vista independiente, no una dependencia de detalle.ts.

## Ejecutar

Con Node.js 24.15 o posterior de la serie 24 y npm, desde la carpeta del proyecto:

1. `npm ci` — instalar las dependencias según el lockfile.
2. `npm run build` — comprobar la compilación.
3. `npm test` — ejecutar pruebas unitarias.
4. `npm start` — abrir la aplicación local.

Para capturas y pruebas de navegador: `npx playwright install chromium` y `npm run test:browser`. La primera instalación requiere Internet. La aplicación usa recursos y datos locales, sin backend obligatorio.

## Reto

Agrega una pantalla de estado vacío y verifica el comportamiento con JSON [].
