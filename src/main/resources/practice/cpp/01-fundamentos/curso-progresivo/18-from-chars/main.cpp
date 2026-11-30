// from_chars permite validar la conversión sin excepciones ni caracteres sobrantes.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <charconv>
#include <iostream>
#include <string_view>
#include <system_error>
bool entero(std::string_view texto, int& valor) {
    auto [fin, error] = std::from_chars(texto.data(), texto.data() + texto.size(), valor);
    return error == std::errc{} && fin == texto.data() + texto.size();
}
int main() {
    int x = 0;
    if (entero("42", x)) std::cout << x << '\n';
    std::cout << std::boolalpha << entero("42x", x) << '\n';
}

// Salida esperada:
// 42
// false
