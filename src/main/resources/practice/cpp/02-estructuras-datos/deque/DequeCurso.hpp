// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <deque>
#include <stdexcept>
#include <utility>

/**
 * std::deque es un contenedor nativo de C++ con doble extremo.
 * push_front/back y pop_front/back O(1) amortizado. A diferencia
 * de std::vector, no asegura un almacenamiento plano contiguo.
 */
template<class T>
class DequeCurso {
    std::deque<T> datos;
public:
    // Agrega un elemento al extremo delantero mediante el contrato de deque.
    void insertarPrimero(T v){datos.push_front(std::move(v));}
    // Agrega un elemento al extremo posterior sin desplazar toda la secuencia.
    void insertarUltimo(T v){datos.push_back(std::move(v));}
    // Extrae el elemento delantero y rechaza la operación sobre una estructura vacía.
    T quitarPrimero(){
        if(datos.empty())throw std::out_of_range("Deque vacío");
        T v=std::move(datos.front());datos.pop_front();return v;
    }
    // Extrae el elemento posterior; permite comportamiento LIFO junto con insertarUltimo.
    T quitarUltimo(){
        if(datos.empty())throw std::out_of_range("Deque vacío");
        T v=std::move(datos.back());datos.pop_back();return v;
    }
};

// Salida esperada:
//   Deque correcta
