// transform aplica una función al valor existente; un optional vacío permanece vacío.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <optional>
int main() {
    std::optional<int> cantidad = 5;
    std::optional<int> vacia;
    auto doble = [](int x) { return x*2; };
    std::cout << cantidad.transform(doble).value_or(0) << '\n';
    std::cout << vacia.transform(doble).value_or(0) << '\n';
}

// Salida esperada:
// 10
// 0
