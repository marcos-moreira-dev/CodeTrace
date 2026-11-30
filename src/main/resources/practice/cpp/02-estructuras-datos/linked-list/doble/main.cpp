// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ListaDoble.hpp"
#include <iostream>
#include <stdexcept>
#include <vector>

/**
 * Cliente Linked List doble: referencia propietaria hacia siguiente,
 * referencia no propietaria hacia anterior. La diferencia importa:
 * usar dos shared_ptr fuertes crearía ciclos y fugas potenciales.
 *
 * La extracción del extremo cuesta O(1), sin recorridos intermedios.
 */
// Comprueba la simetría de los recorridos y la extracción directa del último nodo.
int main(){
    ListaDoble<int> l;
    for(int x:{2,3,5})l.agregarFinal(x);
    if(l.adelante()!=std::vector<int>({2,3,5}) ||
       l.atras()!=std::vector<int>({5,3,2}) ||
       l.quitarFinal()!=5)throw std::logic_error("Doble");
    std::cout<<"Lista doble OK\n";
}

// Salida esperada:
//   Lista doble OK
