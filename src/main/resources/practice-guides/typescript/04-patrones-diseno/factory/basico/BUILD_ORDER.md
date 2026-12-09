# Fábrica simple — TypeScript 5.9

## Concepto

Una función crea Correo detrás del contrato Notificacion. No hay jerarquía de creadores ni selección por argumento; tampoco se envía un correo real.

## Bottom-up

1. `factory.ts` — Declarar Notificacion, Correo y crearNotificacion.
2. `MainFactory.ts` — Crear la notificación, enviar Listo y comprobar texto.

## Top-down

1. `MainFactory.ts` — Bosquejar el uso y resultado: Crear la notificación, enviar Listo y comprobar texto.
2. `factory.ts` — Declarar Notificacion, Correo y crearNotificacion.
3. `MainFactory.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist factory.ts MainFactory.ts
node dist/MainFactory.js
```

Resultado esperado:

```text
Correo: Listo
```

## Reto

Contrastar con Factory Method, donde la subclase decide el producto.

Esta guía se consulta, no se mecanografía.
