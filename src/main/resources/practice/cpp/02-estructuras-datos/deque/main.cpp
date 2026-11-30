// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "DequeCurso.hpp"
#include <iostream>
#include <stdexcept>
#include <string>

/**
 * Cliente Deque: una estructura puede comportarse como pila y cola.
 * C++ proporciona std::deque sin forzar una lista doble manual;
 * esta se explica en linked-list/doble. Es idiomático aprovechar STL
 * cuando lo que se estudia es el contrato y no la implementación.
 */
// Combina operaciones por ambos extremos y verifica el orden de extracción.
int main(){
    DequeCurso<std::string> d;
    d.insertarPrimero("B");d.insertarPrimero("A");d.insertarUltimo("C");
    if(d.quitarPrimero()!="A"||d.quitarUltimo()!="C"||
       d.quitarUltimo()!="B")throw std::logic_error("Deque");
    std::cout<<"Deque correcta\n";
}

// Salida esperada:
//   Deque correcta
