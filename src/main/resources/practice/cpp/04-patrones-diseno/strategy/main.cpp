// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp estrategias.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "estrategia.hpp"
#include <iostream>
/**
 * Cliente de Strategy y compilación separada con C++20.
 * Una estrategia define cómo calcular el total, otra puede sustituirla
 * sin modificar el cliente. La interfaz es un contrato, la fábrica
 * entrega un unique_ptr y el destructor virtual permite liberar
 * correctamente el objeto concreto.
 *
 */
// Compara dos algoritmos de cálculo sobre el mismo subtotal mediante su contrato común.
int main() {
    auto a = normal(), b = descuento();
    std::cout << a->total(100) << '\n' << b->total(100) << '\n';
}

// Salida esperada:
//   100
//   85
