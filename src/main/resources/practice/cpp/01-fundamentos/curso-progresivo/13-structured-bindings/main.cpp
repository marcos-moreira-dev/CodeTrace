// La desestructuración asigna nombres a los elementos de una estructura o tupla.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <utility>
int main() {
    std::pair<int,int> tramo{3,8};
    auto [inicio,fin] = tramo;
    std::cout << fin - inicio << '\n';
}

// Salida esperada:
// 5
