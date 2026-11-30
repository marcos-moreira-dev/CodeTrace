// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "HeapMaximo.hpp"
#include <iostream>
#include <stdexcept>
#include <vector>

/**
 * Cliente Max heap usando adaptador priority_queue de la STL.
 * Es la ventaja idiomática de C++: no reconstruir siempre una
 * estructura probada. Al extraer sucesivamente se obtiene orden
 * descendente; el heap subyacente no está globalmente ordenado.
 */
// Comprueba que las extracciones sucesivas generan una secuencia descendente.
int main(){
    HeapMaximo h;
    for(int x:{4,1,9,7,2})h.insertar(x);
    for(int x:{9,7,4,2,1})if(h.extraer()!=x)throw std::logic_error("Heap");
    std::cout<<"Max heap correcto\n";
}

// Salida esperada:
//   Max heap correcto
