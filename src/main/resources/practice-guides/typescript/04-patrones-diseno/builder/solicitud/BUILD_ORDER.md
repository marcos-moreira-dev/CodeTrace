# Builder — TypeScript 5.9

## Concepto

El builder mantiene estado mutable, valida ruta y método y entrega un objeto congelado con una copia congelada de cabeceras. readonly es una restricción de tipos, Object.freeze actúa en ejecución. No realiza HTTP.

## Bottom-up

1. `Solicitud.ts` — Declarar Solicitud; implementar SolicitudBuilder y construir.
2. `MainBuilder.ts` — Construir POST /facturas con una cabecera; comprobar campos.

## Top-down

1. `MainBuilder.ts` — Bosquejar el uso y resultado: Construir POST /facturas con una cabecera; comprobar campos.
2. `Solicitud.ts` — Declarar Solicitud; implementar SolicitudBuilder y construir.
3. `MainBuilder.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Solicitud.ts MainBuilder.ts
node dist/MainBuilder.js
```

Resultado esperado:

```text
POST /facturas (1 cabecera)
```

## Reto

Probar una ruta sin barra inicial y modificar el builder después de construir.

Esta guía se consulta, no se mecanografía.
