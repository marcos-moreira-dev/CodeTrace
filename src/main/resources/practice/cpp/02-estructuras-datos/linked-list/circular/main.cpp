// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ListaCircular.hpp"
#include <iostream>
#include <stdexcept>
#include <string>
#include <vector>

/**
 * Cliente lista circular: los enlaces no tienen nodo terminal null.
 * C++ requiere distinguir enlaces lógicos de propiedad de memoria:
 * vector<unique_ptr> libera nodos, Node* modela conexiones.
 * El límite de recorrido es el número de nodos del contenedor.
 */
// Comprueba la lista vacía y la rotación del orden lógico sin mover los nodos.
int main(){
    ListaCircular<std::string> l;
    if(!l.valores().empty())throw std::logic_error("Vacía");
    for(auto x:{"Ana","Luis","Mia"})l.agregar(x);
    l.rotar();
    if(l.valores()!=std::vector<std::string>({"Luis","Mia","Ana"}))
        throw std::logic_error("Circular");
    std::cout<<"Lista circular OK\n";
}

// Salida esperada:
//   Lista circular OK
