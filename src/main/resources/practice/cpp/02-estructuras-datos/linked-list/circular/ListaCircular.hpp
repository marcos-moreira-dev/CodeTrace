// CodeTrace | Referencia: C++20 / g++ 13+ / STL
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o ejemplo
// Ejecutar: ./ejemplo (Linux/WSL; ejemplo.exe en Windows)
// Comandos desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <vector>
#include <utility>

/**
 * Lista CIRCULAR: vector de unique_ptr posee los nodos;
 * punteros crudos son referencias NO propietarias del anillo.
 * Así evitamos ciclos de ownership con shared_ptr/unique_ptr.
 * Insertar O(1) amortizado (vector), rotar O(1), recorrer O(n).
 */
template<class T>
class ListaCircular {
    // El enlace siguiente no es propietario: la memoria pertenece al almacenamiento.
    struct Nodo {
        T dato;
        Nodo* siguiente=nullptr;
        explicit Nodo(T x):dato(std::move(x)){}
    };
    std::vector<std::unique_ptr<Nodo>> almacenamiento;
    Nodo* ultimo=nullptr;
public:
    // Crea un nodo bajo propiedad única y conserva el anillo mediante enlaces no propietarios.
    void agregar(T valor){
        auto n=std::make_unique<Nodo>(std::move(valor));
        Nodo* raw=n.get();
        raw->siguiente=ultimo?ultimo->siguiente:raw;
        if(ultimo)ultimo->siguiente=raw;
        ultimo=raw;
        // Transfiere la propiedad al vector sin cambiar la dirección del nodo reservado.
        almacenamiento.push_back(std::move(n));
    }
    // Avanza el inicio lógico del ciclo en O(1), sin mover objetos.
    void rotar(){if(ultimo)ultimo=ultimo->siguiente;}
    // Visita exactamente los nodos que posee el vector; el anillo no termina en nullptr.
    std::vector<T> valores()const{
        std::vector<T> r;
        if(!ultimo)return r;
        auto n=ultimo->siguiente;
        for(std::size_t i=0;i<almacenamiento.size();i++,n=n->siguiente)r.push_back(n->dato);
        return r;
    }
};

// Salida esperada:
//   Lista circular OK
