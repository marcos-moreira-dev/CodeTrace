// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp LimitesOrdenados.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <vector>
/**
 * lowerBound: primer a[i] >= objetivo. upperBound: primer a[i] >.
 * Precondicion arreglo ascendente; O(log n) tiempo y O(1) espacio.
 */
// Contrato del límite inferior en una secuencia ascendente.
std::size_t lowerBound(const std::vector<int>& a,int objetivo);
// Contrato del límite superior; junto al inferior delimita todas las coincidencias.
std::size_t upperBound(const std::vector<int>& a,int objetivo);

// Salida esperada:
//   Valor 3: [1, 4)
//   Insertar 4 en indice: 4
