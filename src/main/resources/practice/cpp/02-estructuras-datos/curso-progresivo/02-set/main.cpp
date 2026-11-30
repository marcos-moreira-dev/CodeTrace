// set almacena claves únicas y las recorre en orden.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <set>
// Comprueba que las claves repetidas se descartan y que la iteración respeta el orden.
int main() {
    std::set<int> codigos{5,2,5,3};
    for (int x : codigos) std::cout << x << '\n';
}

// Salida esperada:
// 2
// 3
// 5
