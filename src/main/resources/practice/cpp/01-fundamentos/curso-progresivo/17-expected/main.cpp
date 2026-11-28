// expected representa éxito o error previsto mediante tipos explícitos.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <expected>
#include <iostream>
#include <string>
std::expected<int, std::string> dividir(int a, int b) {
    if (b == 0) return std::unexpected(std::string{"Divisor cero"});
    return a / b;
}
int main() {
    auto valido = dividir(12, 3);
    auto invalido = dividir(2, 0);
    std::cout << valido.value() << '\n' << invalido.error() << '\n';
}

// Salida esperada:
// 4
// Divisor cero
