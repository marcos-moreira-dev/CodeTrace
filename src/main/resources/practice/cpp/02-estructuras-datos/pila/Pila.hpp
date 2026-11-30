// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <cstddef>
#include <stdexcept>
#include <utility>
#include <vector>

/**
 * Pila LIFO genérica con vector<T> como almacenamiento.
 * push_back/pop_back cuestan O(1) amortizado; si se amplia
 * la capacidad puede haber movimiento de elementos O(n).
 */
template<class T>
class Pila {
    std::vector<T> datos;
public:
    // Inserta el valor en el extremo que representa la cima.
    void apilar(T valor) { datos.push_back(std::move(valor)); }
    // Extrae el último elemento y reduce la ocupación, rechazando una pila vacía.
    T desapilar() {
        if (datos.empty()) throw std::out_of_range("Pila vacía");
        T valor = std::move(datos.back());
        datos.pop_back();
        return valor;
    }
    // Consulta el número de valores almacenados, no la capacidad reservada.
    std::size_t cantidad() const { return datos.size(); }
};

// Salida esperada:
//   Pila LIFO correcta
