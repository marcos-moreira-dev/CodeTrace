// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ListaDobleCircular.hpp"
#include <iostream>
#include <stdexcept>
#include <vector>

/**
 * Cliente lista doble circular, variant de Linked List.
 *
 * Los enlaces prev/next forman un ciclo, pero la propiedad pertenece
 * a un contenedor de unique_ptr. Es la diferencia entre topología
 * y ciclo de vida, importante para C++ y sus destructores.
 */
// Verifica que los recorridos directo e inverso enumeran los mismos nodos en sentidos opuestos.
int main(){
    ListaDobleCircular<int> l;
    for(int x:{2,3,5})l.agregar(x);
    if(l.valores()!=std::vector<int>({2,3,5}) ||
       l.valores(true)!=std::vector<int>({5,3,2}))
        throw std::logic_error("Doble circular");
    std::cout<<"Doble circular OK\n";
}

// Salida esperada:
//   Doble circular OK
