// find_if devuelve el primer iterador que satisface el predicado, o el iterador final.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <algorithm>
#include <iostream>
#include <vector>
// Localiza el primer número par mediante un predicado aplicado secuencialmente.
int main() {
    std::vector<int> datos{3,5,8,10};
    auto it = std::find_if(datos.begin(), datos.end(), [](int x){return x%2==0;});
    if (it != datos.end()) std::cout << *it << '\n';
}

// Salida esperada:
// 8
