// constexpr permite evaluar una función en compilación cuando sus argumentos son constantes.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
constexpr int cuadrado(int x) { return x*x; }
static_assert(cuadrado(4) == 16);
int main() { std::cout << cuadrado(5) << '\n'; }

// Salida esperada:
// 25
