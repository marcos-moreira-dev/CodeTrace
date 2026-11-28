// g++ -std=c++23 estado.cpp main.cpp -o main.exe
// main.exe

#include "pedido.hpp"
#include <iostream>
int main() {
    Pedido pedido;
    std::cout << pedido.nombre() << '\n';
    pedido.avanzar(); pedido.avanzar();
    std::cout << pedido.nombre() << '\n';
}

// Salida esperada:
// Preparando
// Entregado
