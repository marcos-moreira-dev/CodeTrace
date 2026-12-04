# 01 — Landing comercial: Almendra

## Para qué sirve esta guía
Propone cómo reconstruir el sitio desde una carpeta vacía. No es el orden de ejecución del navegador. Elige un recorrido y escribe el código en una copia; consulta los comentarios sin necesidad de mecanografiarlos todos.

## Bottom-up (recomendado)
1. catalogo.ts: datos ficticios, interfaz y formato de precios.
2. app.ts: componente, estado de variantes y menú.
3. app.html: primero cabecera y hero; después tarjetas, servicios y pie.
4. styles.css: reset, tipografía y foco.
5. app.css: contenedor, grid, tarjetas y adaptación móvil.
6. main.ts e index.html: arranque del sitio. Copia los SVG de recursos.
7. package.json, angular.json y tsconfig.json: configuración. Puedes prepararlos al principio para comprobar cada paso.

## Top-down
Bosqueja app.html con las regiones visuales, identifica los datos y eventos necesarios, implementa app.ts y catalogo.ts, y termina los estilos.

## Híbrido
Arranca con cabecera y hero. Comprueba el navegador, agrega las tarjetas con @for, incorpora las variantes y finalmente el menú móvil. Evita dividir cada sección en un componente sin necesidad.

## Ejecutar
Node.js 24.15 o posterior de la serie 24 y npm. Desde esta carpeta: npm install, npm run build, npm test y npm start. La primera instalación requiere Internet. El sitio en ejecución no usa recursos externos. Para capturas: npx playwright install chromium y npm run test:browser. La prueba guarda imágenes auténticas en capturas/. No se necesita backend.

## Reto
Cambia la proporción del hero a 60/40 y compara con la variante centrada. Añade una especialidad sin modificar el HTML. Revisa el diseño a 1440, 768 y 390 px.
