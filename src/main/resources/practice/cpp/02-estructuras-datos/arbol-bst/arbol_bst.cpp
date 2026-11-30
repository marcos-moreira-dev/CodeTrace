// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp arbol_bst.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "ArbolBST.hpp"

/** Conserva el invariante de orden en cada camino de inserción. */
void insertar(std::unique_ptr<Nodo>& nodo, int dato) {
    if (!nodo) { nodo = std::make_unique<Nodo>(dato); return; }
    if (dato < nodo->dato) insertar(nodo->izq, dato);
    else if (dato > nodo->dato) insertar(nodo->der, dato);
}
// Visita el subárbol izquierdo, la raíz y el derecho para enumerar las claves ordenadas.
void inorden(const std::unique_ptr<Nodo>& nodo, std::vector<int>& salida) {
    if (!nodo) return;
    inorden(nodo->izq, salida);
    salida.push_back(nodo->dato);
    inorden(nodo->der, salida);
}

// Salida esperada:
//   1 3 4 6 7 8 10
