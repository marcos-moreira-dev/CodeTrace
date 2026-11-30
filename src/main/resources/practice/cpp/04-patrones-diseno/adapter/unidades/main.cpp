// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp adapter_unidades.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Sensores.hpp"
#include <iostream>
#include <stdexcept>

/**
 * Cliente Adapter: contratos incompatibles entre Fahrenheit y Celsius.
 *
 * 1. SensorCelsius es el contrato que el negocio conoce.
 * 2. Legado es una API externa que no se modifica.
 * 3. Adaptador contiene una referencia a Legado y traduce la llamada.
 * 4. Este cliente construye objetos y conserva sus vidas útiles.
 *
 * No confundir Adapter con Decorator: el primero traduce contratos,
 * el segundo conserva el contrato y amplía comportamiento.
 */
// Conecta el proveedor incompatible con el consumidor y verifica la conversión.
int main() {
    Legado proveedor;
    Adaptador adaptado(proveedor);
    const SensorCelsius& contrato = adaptado;
    std::cout << "Celsius: " << contrato.leer() << '\n';
    if (contrato.leer() != 25.0) throw std::logic_error("Conversión");
}

// Salida esperada:
//   Celsius: 25
