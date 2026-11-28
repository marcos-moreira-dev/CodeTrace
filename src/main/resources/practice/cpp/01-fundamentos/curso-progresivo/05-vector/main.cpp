// push_back puede realojar el vector; no se deben conservar iteradores que puedan quedar invalidados.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <vector>
int main() {
    std::vector<int> datos{2,4};
    datos.push_back(8);
    std::cout << datos.size() << ' ' << datos.back() << '\n';
}

// Salida esperada:
// 3 8
