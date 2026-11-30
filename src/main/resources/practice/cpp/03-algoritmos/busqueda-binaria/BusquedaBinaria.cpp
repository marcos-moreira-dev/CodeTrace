// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra BusquedaBinaria.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <algorithm>
#include <iostream>
#include <iterator>
#include <vector>
// Busca una clave en una secuencia ordenada y transforma el iterador encontrado en índice.
int main() {
    const std::vector<int> numeros = {2, 4, 8, 12, 16};
    auto posicion = std::lower_bound(numeros.begin(), numeros.end(), 12);
    // La posición de inserción solo representa una coincidencia si existe y contiene el objetivo.
    if (posicion != numeros.end() && *posicion == 12)
        std::cout << std::distance(numeros.begin(), posicion) << '\n';
    return 0;
}

// Salida esperada:
//   3
