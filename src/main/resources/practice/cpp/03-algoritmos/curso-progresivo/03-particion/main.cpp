// partition separa los elementos que cumplen el predicado; no garantiza orden interno.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <algorithm>
#include <iostream>
#include <vector>
// Separa pares e impares y obtiene la cantidad de elementos del primer grupo mediante el límite retornado.
int main() {
    std::vector<int> datos{4,1,8,3,9};
    auto limite = std::partition(datos.begin(), datos.end(), [](int x){return x%2==0;});
    std::cout << std::distance(datos.begin(),limite) << '\n';
}

// Salida esperada:
// 2
