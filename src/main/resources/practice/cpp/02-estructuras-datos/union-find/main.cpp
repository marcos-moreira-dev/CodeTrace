// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "UnionFind.hpp"
#include <iostream>
#include <stdexcept>

/**
 * Cliente Union-Find: conectividad incremental para Kruskal.
 *
 * Compresión de caminos y unión por tamaño dan costo amortizado
 * cercano a constante, no reconstruyen un camino. Se verifica
 * que unir dos veces la misma componente no cambia el contador.
 */
// Comprueba conectividad transitiva, uniones redundantes y cantidad de componentes.
int main(){
    UnionFind d(5);
    if(!d.unir(0,1)||!d.unir(1,2)||d.unir(0,2)||
       !d.conectados(0,2)||d.conectados(0,4)||d.componentes()!=3)
        throw std::logic_error("DSU");
    std::cout<<"Componentes: "<<d.componentes()<<'\n';
}

// Salida esperada:
//   Componentes: 3
