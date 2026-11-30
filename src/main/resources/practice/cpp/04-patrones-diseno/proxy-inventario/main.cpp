// g++ -std=c++23 main.cpp -o main.exe
// main.exe

#include "proxy.hpp"
#include <iostream>
// Contrasta dos representantes del mismo servicio con permisos diferentes.
int main() {
    Real real;
    Proxy visitante(real, false), encargado(real, true);
    std::cout << visitante.cantidad().value_or(-1) << '\n';
    std::cout << encargado.cantidad().value_or(-1) << '\n';
}

// Salida esperada:
// -1
// 12
