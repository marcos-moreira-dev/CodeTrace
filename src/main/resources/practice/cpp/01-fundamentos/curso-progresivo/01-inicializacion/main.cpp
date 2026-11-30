// La inicialización con llaves rechaza conversiones que pierden información.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
int main() {
    int unidades{4}; double precio{2.5};
    std::cout << unidades * precio << '\n';
}

// Salida esperada:
// 10
