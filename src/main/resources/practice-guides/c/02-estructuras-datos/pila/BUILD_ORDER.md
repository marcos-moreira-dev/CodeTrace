# Pila de capacidad fija — C

## Concepto

Una pila LIFO retira primero el último elemento insertado. El contrato declara un tipo opaco Pila; la implementación posee la memoria de los elementos. No se necesita exponer struct Pila al cliente.

## Bottom-up

1. `pila.h` — Declarar tipo opaco y operaciones.
2. `pila.c` — Definir memoria, capacidad, inserción, extracción y destrucción.
3. `main.c` — Construir el cliente y liberar recursos.

## Top-down

1. `main.c` — Bosquejar creación, inserción, extracción y destrucción.
2. `pila.h` — Precisar el contrato.
3. `pila.c` — Implementar almacenamiento propio y validaciones.
4. `main.c` — Completar el cliente.

El bosquejo inicial puede no ejecutarse o compilar hasta completar sus colaboradores.

## Híbrido

1. Implementar creación y destrucción.
2. Añadir insertar y extraer, comprobando lleno y vacío.
3. Ejecutar el cliente y verificar LIFO.

## Comprobación

En una copia con GCC y C17: `gcc -std=c17 -Wall -Wextra main.c pila.c -o pila`; después `./pila` (Linux/WSL). En Windows, usa una salida pila.exe y ejecútala con PowerShell.

Salida esperada:

```text
20
10
```

Trabaja en una copia de los archivos de referencia. Esta guía se consulta, no se mecanografía.
