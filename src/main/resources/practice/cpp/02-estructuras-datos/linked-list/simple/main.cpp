// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ListaSimple.hpp"
#include <iostream>
#include <stdexcept>
#include <vector>

/**
 * Cliente Linked List simple: nodos enlazados por propiedad RAII.
 *
 * A diferencia de Java, C++ expresa la propiedad exclusiva mediante
 * unique_ptr y la liberación se hace al destruir la lista. Agregar al
 * inicio O(1); recorrer O(n). No utilizar new/delete manual.
 */
// Verifica que las inserciones en cabeza producen el orden inverso al de llegada.
int main() {
    ListaSimple<int> l;
    for(int x:{1,2,3})l.agregarPrimero(x);
    if(l.valores()!=std::vector<int>({3,2,1}))throw std::logic_error("Lista");
    std::cout<<"Linked list simple OK\n";
}

// Salida esperada:
//   Linked list simple OK
