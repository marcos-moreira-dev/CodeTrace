// CodeTrace | Referencia: C++23
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "proxy.hpp"
#include <iostream>
// El -1 es una representación elegida por el cliente para una consulta sin acceso.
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
