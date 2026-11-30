// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <vector>
#include <utility>

/**
 * Linked List simple con propiedad exclusiva de nodos vía unique_ptr.
 * Cada Nodo posee siguiente y la lista posee cabeza. Insertar en
 * cabeza O(1); recorrer O(n), espacio O(n), sin new/delete manual.
 */
template<class T>
class ListaSimple {
    // Cada nodo posee exclusivamente el siguiente y almacena el dato.
    struct Nodo {
        T valor;
        std::unique_ptr<Nodo> siguiente;
        // Recibe la propiedad de la cadena que continuará después del nuevo nodo.
        Nodo(T v, std::unique_ptr<Nodo> s)
            : valor(std::move(v)), siguiente(std::move(s)) {}
    };
    std::unique_ptr<Nodo> primero;
public:
    // Transfiere la antigua cabeza al nuevo nodo y lo convierte en la raíz propietaria.
    void agregarPrimero(T v) {
        primero=std::make_unique<Nodo>(std::move(v),std::move(primero));
    }
    // Enumera los elementos sin modificar ni transferir la propiedad de los enlaces.
    std::vector<T> valores() const {
        std::vector<T> r;
        for(const Nodo* n=primero.get();n;n=n->siguiente.get())r.push_back(n->valor);
        return r;
    }
};

// Salida esperada:
//   Linked list simple OK
