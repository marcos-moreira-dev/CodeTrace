# Invocación de scripts — Windows CMD

## Concepto

El cliente invoca otro archivo por CALL y pasa un nombre de operación y un argumento. El auxiliar comprueba la operación y devuelve un código con exit /b. No es una llamada a una etiqueta dentro del mismo archivo.

## Bottom-up

1. `funciones.cmd` — Implementar el despacho de :mensaje y códigos de salida.
2. `main.cmd` — Invocar el archivo auxiliar y manejar errorlevel.

## Top-down

1. `main.cmd` — Bosquejar CALL y el mensaje esperado.
2. `funciones.cmd` — Definir el contrato por argumentos y el código de salida.
3. `main.cmd` — Completar la ruta relativa al script y el manejo de errores.

El bosquejo inicial puede no ejecutarse o compilar hasta completar sus colaboradores.

## Híbrido

1. Probar el auxiliar con :mensaje y un argumento.
2. Conectar CALL desde el cliente.
3. Probar una operación desconocida en una copia.

## Comprobación

Desde la carpeta de una copia en Windows, ejecuta `cmd /c main.cmd`. No hay compilación; CALL permite retornar al cliente tras ejecutar el auxiliar.

Salida esperada:

```text
Evento: Factura 001
```

Trabaja en una copia de los archivos de referencia. Esta guía se consulta, no se mecanografía.
