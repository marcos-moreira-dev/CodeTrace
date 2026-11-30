// Una referencia actúa como alias; una copia ordinaria tiene identidad independiente.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
int main() {
    int a{3}; int& alias = a; int copia = a;
    alias = 8;
    std::cout << a << ' ' << copia << '\n';
}

// Salida esperada:
// 8 3
