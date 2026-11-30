// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "GrafoPonderado.hpp"
#include <iostream>
#include <stdexcept>

/**
 * Cliente grafo ponderado: A->B y B->A no son lo mismo.
 * Las latencias forman pesos y la representación es independiente
 * de Dijkstra/Bellman-Ford. std::unordered_map ofrece un contrato
 * hash, distinto del arreglo de índice entero usado en Java.
 */
// Comprueba la dirección de los arcos y el registro de un vértice sin salidas.
int main(){
    GrafoPonderado g;
    g.conectar("GYE","UIO",12);
    g.conectar("GYE","CUE",18);
    g.conectar("UIO","CUE",8);
    if(g.vecinos("GYE").size()!=2||!g.vecinos("CUE").empty())
        throw std::logic_error("Arcos");
    std::cout<<"Arcos desde GYE: "<<g.vecinos("GYE").size()<<'\n';
}

// Salida esperada:
//   Arcos desde GYE: 2
