// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Ordenamientos.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <vector>

/**
 * Cinco ordenamientos en arreglos de enteros (std::vector<int>).
 *
 * Insertion/Bubble: mejor O(n), peor O(n^2), estables, O(1) aux.
 * Merge: O(n log n), estable si izquierda primero en empate, O(n) aux.
 * Heap: O(n log n), no estable, O(1) aux.
 * Quick pivote final: promedio O(n log n), peor O(n^2), no estable.
 * Todos actuan in-place sobre el vector recibido; no usan std::sort.
 */
namespace Ordenamientos {
// Ordena por inserción estable en el prefijo.
void insercion(std::vector<int>& a);
// Ordena por intercambios adyacentes.
void burbuja(std::vector<int>& a);
// Ordena por división y mezcla de secuencias.
void mezcla(std::vector<int>& a);
// Ordena mediante un montículo máximo.
void heap(std::vector<int>& a);
// Ordena mediante particiones recursivas.
void rapido(std::vector<int>& a);
}

// Salida esperada:
//   Insercion: [1, 2, 3, 5, 7, 8, 9]
//   Burbuja: [1, 2, 3, 5, 7, 8, 9]
//   Mezcla: [1, 2, 3, 5, 7, 8, 9]
//   HeapSort: [1, 2, 3, 5, 7, 8, 9]
//   QuickSort: [1, 2, 3, 5, 7, 8, 9]
