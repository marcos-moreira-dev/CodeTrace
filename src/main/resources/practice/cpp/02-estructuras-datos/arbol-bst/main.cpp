// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp arbol_bst.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ArbolBST.hpp"
#include <iostream>
#include <stdexcept>
#include <vector>

/**
 * Cliente de un BST con nodos que se poseen recursivamente.
 *
 * El recorrido inorden produce una secuencia ascendente por
 * la relación menor/izquierdo, mayor/derecho. El nodo es un
 * objeto y la propiedad se expresa por unique_ptr, no new/delete.
 * Para inserciones ya ordenadas este árbol puede degenerarse.
 */
// Comprueba el orden de búsqueda mediante el recorrido de un árbol con varias ramas.
int main() {
    std::unique_ptr<Nodo> raiz;
    for (int x : {8, 3, 10, 1, 6, 4, 7}) insertar(raiz, x);
    std::vector<int> resultado;
    inorden(raiz, resultado);
    if (resultado != std::vector<int>({1, 3, 4, 6, 7, 8, 10}))
        throw std::logic_error("Orden inorden incorrecto");
    for (int x : resultado) std::cout << x << ' ';
    std::cout << '\n';
}

/*
 * Salida esperada de consola (exacta para los datos del cliente):
 * 1 3 4 6 7 8 10
 * Verificacion: exit code 0 y ninguna excepcion inesperada.
 */
