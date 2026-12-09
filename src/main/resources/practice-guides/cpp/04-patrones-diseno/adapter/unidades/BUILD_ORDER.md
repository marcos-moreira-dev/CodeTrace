# Adapter — C++20

## Concepto

Adaptador conserva una referencia no propietaria a Legado. El proveedor debe vivir durante el uso del adaptador. Se traduce un contrato, no se amplía el mismo.

## Bottom-up

1. `Sensores.hpp` — Declarar SensorCelsius, Legado y Adaptador.
2. `adapter_unidades.cpp` — Definir lectura Fahrenheit y conversión Celsius.
3. `main.cpp` — Construir proveedor y adaptador; consultar mediante SensorCelsius.

## Top-down

1. `main.cpp` — Bosquejar el resultado y las operaciones requeridas: Construir proveedor y adaptador; consultar mediante SensorCelsius.
2. `Sensores.hpp` — Declarar SensorCelsius, Legado y Adaptador.
3. `adapter_unidades.cpp` — Definir lectura Fahrenheit y conversión Celsius.
4. `main.cpp` — Completar el cliente y comprobar.

## Híbrido

1. Definir el contrato mínimo y reconstruir una operación en una copia.
2. Completar las operaciones y comprobar el cliente original.
3. Revisar el resultado y los invariantes del ejemplo.

## Comprobación

Desde una copia de la carpeta, con g++ 13+ y C++20:

```sh
g++ -std=c++20 -Wall -Wextra -Werror adapter_unidades.cpp main.cpp -o ejemplo
./ejemplo
```

El comando enumera cada unidad de traducción una sola vez. Los .hpp se incluyen desde las unidades .cpp; el enlazador reúne sus definiciones. En Windows con MinGW compatible, usa `-o ejemplo.exe` y ejecuta `.\ejemplo.exe`.

El orden de escritura no es el de compilación. Los bocetos pueden no compilar hasta completar sus colaboradores.

Resultado esperado:

```text
Celsius: 25
```

Esta guía se consulta, no se mecanografía.
