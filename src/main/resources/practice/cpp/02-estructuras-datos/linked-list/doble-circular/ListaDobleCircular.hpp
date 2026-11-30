// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <vector>
#include <utility>

/**
 * Lista doble circular: un almacenamiento RAII independiente de
 * enlaces bidireccionales de observación. first.prev=last;
 * last.next=first. Recorrer O(n), insertar O(1) amortizado.
 */
template<class T>
class ListaDobleCircular {
    // Representa los dos enlaces del ciclo como referencias no propietarias.
    struct Nodo{
        T dato;
        Nodo* anterior=nullptr;
        Nodo* siguiente=nullptr;
        // Inicializa el valor antes de enlazarlo con sus vecinos.
        explicit Nodo(T valor):dato(std::move(valor)){}
    };
    std::vector<std::unique_ptr<Nodo>> almacenamiento;
    Nodo* ultimo=nullptr;
public:
    // Inserta entre el último y el primero y conserva los cuatro enlaces bidireccionales afectados.
    void agregar(T valor){
        auto n=std::make_unique<Nodo>(std::move(valor));
        auto raw=n.get();
        // Un único nodo se referencia a sí mismo en ambos sentidos.
        if(!ultimo){raw->anterior=raw;raw->siguiente=raw;}
        else{
            auto primero=ultimo->siguiente;
            raw->anterior=ultimo;raw->siguiente=primero;
            ultimo->siguiente=raw;primero->anterior=raw;
        }
        ultimo=raw;
        almacenamiento.push_back(std::move(n));
    }
    // Recorre una sola vuelta del ciclo en el sentido seleccionado, limitado por el número de nodos.
    std::vector<T> valores(bool inverso=false)const{
        std::vector<T> r;
        if(!ultimo)return r;
        auto n=inverso?ultimo:ultimo->siguiente;
        for(std::size_t i=0;i<almacenamiento.size();i++){
            r.push_back(n->dato);
            n=inverso?n->anterior:n->siguiente;
        }
        return r;
    }
};

// Salida esperada:
//   Doble circular OK
