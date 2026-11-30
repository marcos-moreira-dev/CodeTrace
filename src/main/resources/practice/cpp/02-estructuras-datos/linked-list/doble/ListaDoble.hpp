// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <stdexcept>
#include <vector>
#include <utility>

/**
 * Lista DOBLE: next es propietario único, prev es puntero observador.
 * El último nodo se libera en O(1) al desconectar el unique_ptr
 * del penúltimo; recorrer O(n), memoria O(n).
 */
template<class T>
class ListaDoble {
    // Distingue el enlace propietario al sucesor del enlace observador al predecesor.
    struct Nodo {
        T dato;
        std::unique_ptr<Nodo> siguiente;
        Nodo* anterior=nullptr;
        // Construye un nodo aislado transfiriendo el valor.
        explicit Nodo(T v):dato(std::move(v)){}
    };
    std::unique_ptr<Nodo> primero;
    Nodo* ultimo=nullptr;
public:
    // Anexa un nodo conservando los enlaces en ambos sentidos y la propiedad de la cadena.
    void agregarFinal(T valor){
        auto n=std::make_unique<Nodo>(std::move(valor));
        Nodo* raw=n.get();
        raw->anterior=ultimo;
        if(ultimo)ultimo->siguiente=std::move(n);
        else primero=std::move(n);
        ultimo=raw;
    }
    // Desconecta el último nodo de su propietario y actualiza la cola en tiempo constante.
    T quitarFinal(){
        if(!ultimo)throw std::out_of_range("Lista vacía");
        T v=std::move(ultimo->dato);
        Nodo* anterior=ultimo->anterior;
        if(anterior)anterior->siguiente.reset();
        else primero.reset();
        ultimo=anterior;
        return v;
    }
    // Recorre los sucesores desde la cabeza.
    std::vector<T> adelante()const{
        std::vector<T> r;
        for(auto n=primero.get();n;n=n->siguiente.get())r.push_back(n->dato);
        return r;
    }
    // Recorre los predecesores no propietarios desde la cola.
    std::vector<T> atras()const{
        std::vector<T> r;
        for(auto n=ultimo;n;n=n->anterior)r.push_back(n->dato);
        return r;
    }
};

// Salida esperada:
//   Lista doble OK
