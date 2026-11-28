// Una vista de filtro selecciona elementos perezosamente; no crea por sí sola un nuevo vector.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <ranges>
#include <vector>
int main() {
    std::vector<int> datos{1,2,3,4,5};
    auto pares = datos | std::views::filter([](int x){return x%2==0;});
    for (int n : pares) std::cout << n << '\n';
}

// Salida esperada:
// 2
// 4
