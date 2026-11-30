// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp InsercionBinaria.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <vector>
/**
 * Binary Insertion Sort: comparaciones O(n log n), pero desplazar
 * datos cuesta O(n²); total sigue O(n²), memoria O(1), estable.
 */
// Contrato de ordenamiento estable que modifica el vector recibido.
void insercionBinaria(std::vector<int>& datos);

// Salida esperada:
//   Insercion binaria: [1, 2, 3, 3, 5]
