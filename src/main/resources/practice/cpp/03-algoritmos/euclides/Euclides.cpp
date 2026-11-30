// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra Euclides.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <iostream>
#include <numeric>
// Utiliza el contrato de std::gcd para calcular el máximo común divisor sin implementar nuevamente Euclides.
int main() {
    std::cout << "MCD: " << std::gcd(48, 18) << '\n';
    return 0;
}

// Salida esperada:
//   MCD: 6
