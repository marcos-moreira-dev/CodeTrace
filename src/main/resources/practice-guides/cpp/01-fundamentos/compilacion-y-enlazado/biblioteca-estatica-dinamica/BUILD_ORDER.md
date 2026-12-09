# Bibliotecas estáticas y compartidas — C++20

## Concepto

El encabezado declara la API; el .cpp aporta definiciones. El script crea .a mediante ar y .so con -fPIC -shared, enlaza dos clientes y compara sus salidas. No demuestra compatibilidad ABI entre compiladores.

## Bottom-up

1. `operaciones.hpp` — Declarar sumar y multiplicar en namespace didactico.
2. `operaciones.cpp` — Definir las dos funciones.
3. `main.cpp` — Consumir las operaciones y comprobar 7 y 12.
4. `compilar.sh` — Preparar las dos formas de enlazado y verificar equivalencia.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Consumir las operaciones y comprobar 7 y 12.
2. `operaciones.hpp` — Declarar sumar y multiplicar en namespace didactico.
3. `operaciones.cpp` — Definir las dos funciones.
4. `compilar.sh` — Preparar las dos formas de enlazado y verificar equivalencia.
5. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Construir y comparar ambos binarios mediante el script.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
sh -n compilar.sh
sh compilar.sh
```

Usar Linux o WSL con POSIX sh y ar. El script crea y elimina sus artefactos temporales; compilar directamente ambos .cpp no demuestra las variantes de enlazado.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
Estática: Suma=7, producto=12
Dinámica: Suma=7, producto=12
OK: binarios equivalentes con enlazado diferente
```

Esta guía se consulta, no se mecanografía.
