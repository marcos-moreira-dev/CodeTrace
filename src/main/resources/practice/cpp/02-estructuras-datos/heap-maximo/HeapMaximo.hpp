// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <queue>
#include <vector>
#include <stdexcept>

/**
 * Max heap idiomático C++20: std::priority_queue<int> usa
 * un heap binario por defecto, con el máximo en top().
 * push/pop O(log n), top O(1). Para estudiar sift-down manual
 * comparar con Java/TypeScript/Python.
 */
class HeapMaximo{
    std::priority_queue<int> heap;
public:
    // Agrega una prioridad dejando que la STL restaure el montículo.
    void insertar(int valor){heap.push(valor);}
    // Retira la raíz máxima y conserva el orden parcial del montículo restante.
    int extraer(){
        if(heap.empty())throw std::out_of_range("Heap vacío");
        int v=heap.top();heap.pop();return v;
    }
};

// Salida esperada:
//   Max heap correcto
