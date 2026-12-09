# Composición mediante tuberías — Bash

## Concepto

Una tubería conecta la salida estándar de un productor con la entrada de otro proceso o función. El ejercicio normaliza texto y filtra las líneas que comienzan por factura. Usa Bash 5+ (source y pipefail); no debe ejecutarse como un script POSIX sh genérico.

## Bottom-up

1. `funciones.sh` — Definir normalizar mediante tr y filtrar_facturas mediante grep.
2. `main.sh` — Cargar el auxiliar y componer printf, normalizar y filtrar_facturas.

## Top-down

1. `main.sh` — Bosquejar el pipeline y el resultado deseado.
2. `funciones.sh` — Definir las transformaciones que necesita el cliente.
3. `main.sh` — Completar la resolución de ruta y source.

El bosquejo inicial puede no ejecutarse o compilar hasta completar sus colaboradores.

## Híbrido

1. Probar normalización de mayúsculas.
2. Añadir filtro por prefijo.
3. Encadenar las funciones y comprobar el texto final.

## Comprobación

En una copia en Linux/WSL con Bash 5+, ejecuta `bash -n main.sh` y `bash -n funciones.sh` para sintaxis; después `bash main.sh`.

Salida esperada:

```text
factura 001
factura 003
```

Trabaja en una copia de los archivos de referencia. Esta guía se consulta, no se mecanografía.
