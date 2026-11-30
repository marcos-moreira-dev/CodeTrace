// std::array conserva tamaño fijo y ofrece iteradores compatibles con los algoritmos estándar.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <array>
#include <iostream>
#include <numeric>
int main() {
    std::array<int,3> valores{2,4,6};
    std::cout << std::accumulate(valores.begin(), valores.end(), 0) << '\n';
}

// Salida esperada:
// 12
