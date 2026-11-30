// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <stdexcept>
#include <utility>

/** Queue FIFO con unique_ptr next y tail no propietario. O(1) ambas operaciones. */
template<class T>
class ColaEnlazada {
    // Cada nodo posee a su sucesor; el último puntero de la cola solo observa un nodo existente.
    struct Nodo{
        T valor;
        std::unique_ptr<Nodo> siguiente;
        // Inicializa el nodo transfiriendo el valor recibido.
        explicit Nodo(T v):valor(std::move(v)){}
    };
    std::unique_ptr<Nodo> primero;
    Nodo* ultimo=nullptr;
public:
    // Anexa un nodo al extremo posterior en tiempo constante y conserva la propiedad de la cadena.
    void encolar(T v){
        auto n=std::make_unique<Nodo>(std::move(v));
        Nodo* raw=n.get();
        if(ultimo)ultimo->siguiente=std::move(n);
        else primero=std::move(n);
        ultimo=raw;
    }
    // Extrae la cabeza y transfiere su sucesor a la raíz propietaria; si se vacía la cola, invalida también el puntero al último.
    T desencolar(){
        if(!primero)throw std::out_of_range("Cola vacía");
        T v=std::move(primero->valor);
        primero=std::move(primero->siguiente);
        if(!primero)ultimo=nullptr;
        return v;
    }
    // Consulta si existe una cabeza que pueda extraerse.
    bool vacia()const{return !primero;}
};

// Salida esperada:
//   Cola enlazada OK
