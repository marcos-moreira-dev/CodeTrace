// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra grafo_adyacencia.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <iostream>
#include <map>
#include <string>
#include <vector>

/**
 * Cliente de representación de un grafo mediante listas de adyacencia.
 *
 * Un map almacena cada vértice junto a sus vecinos; no hay matriz
 * VxV, por lo que el espacio para la representación es O(V+E).
 * La arista dirigida A->B no implica una relación en sentido inverso.
 */
// Asocia cada identificador de vértice con sus aristas salientes.
using Grafo = std::map<std::string, std::vector<std::string>>;
// Construye un grafo dirigido y muestra los destinos de cada vértice.
int main() {
    Grafo grafo;
    grafo["A"] = {"B", "C"};
    grafo["B"] = {"D"};
    grafo["C"] = {};
    grafo["D"] = {};
    for (const auto& [vertice, vecinos] : grafo) {
        std::cout << vertice << " -> ";
        for (const auto& vecino : vecinos) std::cout << vecino << ' ';
        std::cout << '\n';
    }
}

// Salida esperada:
//   A -> B C 
//   B -> D 
//   C -> 
//   D ->
