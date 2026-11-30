// Una función virtual permite seleccionar el comportamiento según el tipo dinámico del objeto.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
struct Figura {
    virtual int area() const = 0;
    virtual ~Figura() = default;
};
struct Cuadrado : Figura { int area() const override { return 16; } };
int main() { Cuadrado c; const Figura& f = c; std::cout << f.area() << '\n'; }

// Salida esperada:
// 16
