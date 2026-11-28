// Las vistas de rangos componen operaciones perezosas sobre la colección original.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <ranges>
#include <vector>
int main() {
    std::vector<int> datos{1, 2, 3, 4};
    auto vista = datos | std::views::filter([](int x) { return x % 2 == 0; })
                       | std::views::transform([](int x) { return x * x; });
    for (int x : vista) std::cout << x << '\n';
}

// Salida esperada:
// 4
// 16
