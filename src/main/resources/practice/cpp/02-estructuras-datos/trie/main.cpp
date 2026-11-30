// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Trie.hpp"
#include <iostream>
#include <stdexcept>

/**
 * Cliente Trie: un prefijo presente no equivale a una palabra.
 *
 * Usamos string_view para no copiar texto al buscar y unique_ptr
 * para expresar propiedad de subárboles; los caracteres se tratan
 * como bytes de codificación, no como grafemas Unicode completos.
 */
// Verifica palabras con prefijo común, una búsqueda ausente y un prefijo no terminal.
int main(){
    Trie t;
    t.insertar("casa");t.insertar("casco");
    if(!t.prefijo("cas")||t.contiene("cas")||
       !t.contiene("casa")||t.contiene("cama"))throw std::logic_error("Trie");
    std::cout<<"Trie de prefijos OK\n";
}

// Salida esperada:
//   Trie de prefijos OK
