// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp arbol_bst.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <vector>

/**
 * Árbol BST administrado por propiedad exclusiva de sus hijos.
 * Insertar y buscar O(h), con h altura; peor O(n) sin balanceo.
 * El destructor de unique_ptr libera el árbol de forma recursiva.
 */
struct Nodo {
    int dato;
    std::unique_ptr<Nodo> izq, der;
    explicit Nodo(int x) : dato(x) {}
};

// Inserta una clave única modificando el enlace propietario cuando corresponde.
void insertar(std::unique_ptr<Nodo>& nodo, int dato);
// Agrega las claves en orden ascendente sin modificar el árbol.
void inorden(const std::unique_ptr<Nodo>& nodo, std::vector<int>& salida);

// Salida esperada:
//   1 3 4 6 7 8 10
