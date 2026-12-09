# Bibliotecas estáticas y compartidas — C

## Concepto

El cliente usa el mismo contrato para dos estrategias de enlazado. Una biblioteca estática .a aporta código objeto al enlazar; una biblioteca compartida .so se carga mediante el mecanismo dinámico de Linux. No se trata de Factory ni de dos implementaciones de la lógica de negocio.

## Bottom-up

1. `operaciones.h` — Declarar sumar y multiplicar.
2. `operaciones.c` — Implementar ambas funciones detrás del contrato.
3. `main.c` — Consumir la API y comprobar los resultados.
4. `compilar.sh` — Construir y comparar ambas variantes en un directorio temporal.

## Top-down

1. `main.c` — Bosquejar el consumo de la biblioteca.
2. `operaciones.h` — Definir las declaraciones requeridas.
3. `operaciones.c` — Implementar las operaciones.
4. `compilar.sh` — Definir ambas recetas de enlazado.
5. `main.c` — Completar las comprobaciones.

El bosquejo inicial puede no ejecutarse o compilar hasta completar sus colaboradores.

## Híbrido

1. Compilar y comprobar el cliente.
2. Crear el objeto .o y archivo .a; enlazar el cliente estático.
3. Crear .so con -fPIC y -shared; enlazar con ruta de carga relativa.
4. Comparar resultados y limpiar artefactos temporales.

## Comprobación

Desde una copia en Linux o WSL con POSIX sh, GCC 13+ y ar, ejecuta `sh compilar.sh`. `sh -n compilar.sh` solo comprueba sintaxis; no demuestra el enlazado. Compilar todos los .c directamente tampoco demuestra las dos variantes. El script crea y elimina su propio directorio temporal.

Salida esperada:

```text
Estática: Suma=7, producto=12
Dinámica: Suma=7, producto=12
OK: enlazado estático y compartido equivalentes
```

Trabaja en una copia de los archivos de referencia. Esta guía se consulta, no se mecanografía.
