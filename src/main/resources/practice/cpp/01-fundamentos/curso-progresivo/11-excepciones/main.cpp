// La excepción transporta el fallo hasta un manejador; el flujo normal se interrumpe.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <stdexcept>
int dividir(int a, int b) {
    if (b == 0) throw std::invalid_argument("Divisor cero");
    return a / b;
}
int main() {
    try { std::cout << dividir(6,0) << '\n'; }
    catch (const std::invalid_argument& error) { std::cout << error.what() << '\n'; }
}

// Salida esperada:
// Divisor cero
