# Observer con estado — TypeScript 5.9

## Concepto

El emisor conserva un número y una colección de callbacks. actualizar modifica el valor y notifica de forma síncrona; no admite desuscripción.

## Bottom-up

1. `observador.ts` — Definir Escucha, Observador, suscribir y actualizar.
2. `MainObserverBasico.ts` — Registrar pantalla y auditoria, actualizar a 42 y verificar dos notificaciones.

## Top-down

1. `MainObserverBasico.ts` — Bosquejar el uso y resultado: Registrar pantalla y auditoria, actualizar a 42 y verificar dos notificaciones.
2. `observador.ts` — Definir Escucha, Observador, suscribir y actualizar.
3. `MainObserverBasico.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist observador.ts MainObserverBasico.ts
node dist/MainObserverBasico.js
```

Resultado esperado:

```text
[ 'pantalla:42', 'auditoria:42' ]
```

## Reto

Añadir un tercer listener y comprobar el orden.

Esta guía se consulta, no se mecanografía.
