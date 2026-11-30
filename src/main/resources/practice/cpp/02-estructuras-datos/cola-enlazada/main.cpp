// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ColaEnlazada.hpp"
#include <iostream>
#include <stdexcept>
#include <string>

/**
 * Cliente cola enlazada: observar la propiedad RAII al extraer la
 * cabeza y reestablecer tail=nullptr cuando se queda vacía.
 * Comparar con std::queue y un buffer circular de capacidad fija.
 */
// Comprueba FIFO y reutilización de la cola después de extraer todos sus nodos.
int main(){
    ColaEnlazada<std::string> q;
    q.encolar("A");q.encolar("B");
    if(q.desencolar()!="A"||q.desencolar()!="B")throw std::logic_error("FIFO");
    q.encolar("C");
    if(q.desencolar()!="C"||!q.vacia())throw std::logic_error("Tail");
    std::cout<<"Cola enlazada OK\n";
}

// Salida esperada:
//   Cola enlazada OK
