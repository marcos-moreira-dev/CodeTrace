# insercion — TypeScript

insercion modifica el arreglo in-place; es un módulo exportado.

Archivos: `insercion.ts`.

## Bottom-up

Bucle exterior → guarda clave → desplaza mayores → coloca clave; prueba desde otro archivo.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Ordena [3,1,2,1]; predice cada prefijo.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
