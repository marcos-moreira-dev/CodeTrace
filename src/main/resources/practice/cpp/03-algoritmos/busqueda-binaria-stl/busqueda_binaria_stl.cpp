// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra busqueda_binaria_stl.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <algorithm>
#include <iostream>
#include <vector>
/**
 * Cliente de lower_bound: localiza el primer elemento no menor
 * que un objetivo. El rango debe estar ordenado previamente;
 * comprobar igualdad es necesario porque encontrar la posición
 * de inserción no equivale a encontrar el dato.
 * En vector, O(log n) comparaciones y espacio O(1).
 */
// Localiza la primera aparición de una clave repetida mediante lower_bound y verifica igualdad.
int main() {
    const std::vector<int> datos{1, 3, 3, 8, 13};
    auto it = std::lower_bound(datos.begin(), datos.end(), 3);
    if (it != datos.end() && *it == 3)
        std::cout << "Índice: " << (it - datos.begin()) << '\n';
}

// Salida esperada:
//   Índice: 1
