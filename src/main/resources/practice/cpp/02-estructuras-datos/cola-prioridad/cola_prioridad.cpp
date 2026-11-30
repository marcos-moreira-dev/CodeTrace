// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra cola_prioridad.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <functional>
#include <iostream>
#include <queue>
#include <vector>
/**
 * Cliente de cola de prioridad: heap de la biblioteca estándar.
 * greater<> hace que el menor entero salga primero. Insertar
 * y extraer cuestan O(log n), consultar la raíz O(1).
 * Compárese con la implementación manual de heap en Java.
 */
// Utiliza un montículo mínimo de la STL para extraer prioridades en orden creciente.
int main() {
    std::priority_queue<int, std::vector<int>, std::greater<int>> cola;
    for (int p : {7, 2, 9, 1, 5}) cola.push(p);
    while (!cola.empty()) {
        std::cout << cola.top() << '\n';
        cola.pop();
    }
}

// Salida esperada:
//   1
//   2
//   5
//   7
//   9
