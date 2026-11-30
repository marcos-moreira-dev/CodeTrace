// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Pila.hpp"
#include <iostream>
#include <stdexcept>
#include <string>

/**
 * Cliente LIFO con template y move semantics.
 *
 * La implementación de pila es genérica; no asume números.
 * Mover valores evita copias cuando T es costoso o no copiable.
 * La capacidad de vector crece amortizadamente, no como una
 * lista enlazada. std::stack es la alternativa estándar.
 */
// Verifica LIFO con elementos de texto y comprueba el tamaño restante.
int main() {
    Pila<std::string> pila;
    pila.apilar("A"); pila.apilar("B"); pila.apilar("C");
    if (pila.desapilar() != "C" || pila.desapilar() != "B"
        || pila.cantidad() != 1) throw std::logic_error("LIFO");
    std::cout << "Pila LIFO correcta\n";
}

// Salida esperada:
//   Pila LIFO correcta
