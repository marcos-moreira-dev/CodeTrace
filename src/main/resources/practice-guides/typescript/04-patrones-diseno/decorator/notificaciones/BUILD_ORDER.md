# Decorator — TypeScript 5.9

## Concepto

Prefijo mantiene el mismo contrato Notificador y delega al objeto interno. Es composición de objetos, no sintaxis de decoradores TypeScript.

## Bottom-up

1. `decorator_notificaciones.ts` — Declarar Notificador, Consola y Prefijo.
2. `MainDecorator.ts` — Envolver Consola con [INFO] y enviar Servicio activo.

## Top-down

1. `MainDecorator.ts` — Bosquejar el uso y resultado: Envolver Consola con [INFO] y enviar Servicio activo.
2. `decorator_notificaciones.ts` — Declarar Notificador, Consola y Prefijo.
3. `MainDecorator.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist decorator_notificaciones.ts MainDecorator.ts
node dist/MainDecorator.js
```

Resultado esperado:

```text
Enviado: [INFO] Servicio activo
```

## Reto

Encadenar dos prefijos y predecir el orden.

Esta guía se consulta, no se mecanografía.
