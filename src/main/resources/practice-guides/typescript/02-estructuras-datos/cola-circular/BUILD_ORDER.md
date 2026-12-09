# Cola circular — TypeScript

Dos implementaciones independientes: `cola_circular.ts` almacena números y utiliza dos índices; `ColaCircular.ts` es genérica y calcula la posición con inicio + cantidad. `MainColaCircular.ts` importa exclusivamente la versión genérica.

## Bottom-up

1. `ColaCircular.ts` — Definir capacidad, constructor, encolar y extraer; distinguir lleno de vacío mediante cantidad.
2. `MainColaCircular.ts` — Crear una cola de cadenas y comprobar FIFO.

## Top-down

1. `MainColaCircular.ts` — Bosquejar el uso de una cola genérica con capacidad tres.
2. `ColaCircular.ts` — Definir e implementar las operaciones que necesita el cliente.
3. `MainColaCircular.ts` — Completar y ejecutar el cliente.

La variante numérica `cola_circular.ts` puede estudiarse antes o después, de manera independiente; no es un colaborador del cliente genérico.

## Híbrido y comprobación

1. Implementar la capacidad y encolar un primer elemento.
2. Incorporar extraer y verificar FIFO.
3. Probar reutilización circular, cola llena y vacía en una copia o cliente temporal.

El cliente original imprime:

```text
reporte
correo factura
```

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente ejemplos independientes, añade `--moduleDetection force` cuando necesites evitar compartir ámbito global. No se necesita un framework.
