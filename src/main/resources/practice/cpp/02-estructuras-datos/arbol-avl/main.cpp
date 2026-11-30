// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ArbolAVL.hpp"
#include <iostream>
#include <numeric>
#include <stdexcept>
#include <vector>

/**
 * Cliente AVL: inserción ya ordenada, adversa para un BST simple.
 *
 * Las rotaciones cambian la PROPIEDAD de los subárboles mediante
 * move semantics; unique_ptr evita fugas, pero obliga a razonar
 * sobre transferencias. Validamos inorden y altura de cada nodo.
 */
// Inserta claves crecientes y comprueba que las rotaciones evitan la degeneración del árbol.
int main(){
    ArbolAVL arbol;
    for(int i=1;i<=15;i++)arbol.insertar(i);
    std::vector<int> esperado(15);
    std::iota(esperado.begin(),esperado.end(),1);
    if(arbol.inorden()!=esperado||arbol.altura()>5)
        throw std::logic_error("AVL");
    std::cout<<"Altura AVL: "<<arbol.altura()<<'\n';
}

/*
 * Salida esperada de consola (exacta para los datos del cliente):
 * Altura AVL: 4
 * Verificacion: exit code 0 y ninguna excepcion inesperada.
 */
