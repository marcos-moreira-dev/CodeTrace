# 08 — Pedidos Almendra

## Para qué sirve esta guía

Consulta primero DOMINIO.md y, cuando necesites referencias visuales, DISENO.md en el árbol de CodeTrace. Elige un recorrido para reconstruir el proyecto en una copia; no es el orden de ejecución del navegador.

## Preparación

Copia `package.json`, `package-lock.json`, `angular.json`, `tsconfig.json`, `vitest.config.ts` y `playwright.config.ts`. Conserva los recursos locales incluidos en el proyecto (imágenes, iconos, datos y otros archivos, según corresponda). Estos archivos de configuración y recursos se pueden copiar antes de comenzar; no es necesario mecanografiarlos.

## Bottom-up

1. `productos.ts` — Definir productos, cantidades y centavos.
2. `carrito.service.ts` — Gestionar líneas, cantidades y derivados.
3. `app.ts` — Conectar servicio y formulario de pedido.
4. `app.html` — Bosquejar tienda, carrito y confirmación.
5. `styles.css` — Preparar estilos globales y reglas de foco.
6. `app.css` — Componer y adaptar la interfaz.
7. `index.html` — Preparar el documento anfitrión.
8. `main.ts` — Arrancar Angular con los proveedores de la referencia.
9. `_pruebas/carrito.test.ts` — Comprobar modelo o reglas.
10. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

## Top-down

1. `app.html` — Bosquejar tienda, carrito y confirmación. Identificar los datos y eventos necesarios.
2. `app.ts` — Bosquejar el contrato de la interfaz.
3. `productos.ts` — Definir productos, cantidades y centavos.
4. `carrito.service.ts` — Gestionar líneas, cantidades y derivados.
5. `app.ts` — Conectar servicio y formulario de pedido.
6. `app.html` — Completar enlaces, eventos y estados de la vista.
7. `styles.css` — Preparar estilos globales y reglas de foco.
8. `app.css` — Componer y adaptar la interfaz.
9. `index.html` — Preparar el documento anfitrión.
10. `main.ts` — Arrancar Angular con los proveedores de la referencia.
11. `_pruebas/carrito.test.ts` — Comprobar modelo o reglas.
12. `_pruebas/app.spec.ts` — Comprobar la interacción en navegador.

Los primeros bocetos pueden no compilar hasta completar las referencias.

## Híbrido

1. Añadir producto.
2. Modificar cantidad.
3. Calcular importe.
4. Confirmar el pedido ficticio.

## Comprobación

Comprobar cantidades, total y confirmación sin pago real.

## Ejecutar

Con Node.js 24.15 o posterior de la serie 24 y npm, desde la carpeta del proyecto:

1. `npm ci` — instalar las dependencias según el lockfile.
2. `npm run build` — comprobar la compilación.
3. `npm test` — ejecutar pruebas unitarias.
4. `npm start` — abrir la aplicación local.

Para capturas y pruebas de navegador: `npx playwright install chromium` y `npm run test:browser`. La primera instalación requiere Internet. La aplicación usa recursos y datos locales, sin backend obligatorio.

## Reto

Agrega una regla de pedido mínimo y su prueba.
