// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <vector>
#include <algorithm>
#include <cmath>
#include <stdexcept>

/**
 * AVL con unique_ptr y rotaciones mediante std::move.
 * La propiedad del subárbol se transfiere explícitamente, sin
 * crear nodos compartidos. Invariante |altura(izq)-altura(der)|<=1.
 * Insertar O(log n), memoria O(n).
 */
class ArbolAVL{
    // Cada nodo posee exclusivamente sus subárboles y conserva su altura para calcular el balance.
    struct Nodo{
        int valor,altura=1;
        std::unique_ptr<Nodo> izq,der;
        // Inicializa una hoja de altura uno.
        explicit Nodo(int x):valor(x){}
    };
    std::unique_ptr<Nodo> raiz;
    // Considera que un subárbol vacío tiene altura cero.
    static int h(const std::unique_ptr<Nodo>& n){return n?n->altura:0;}
    // Recalcula la altura a partir del mayor de los dos hijos.
    static void actualizar(Nodo& n){n.altura=1+std::max(h(n.izq),h(n.der));}
    // Transfiere la propiedad de los subárboles para elevar al hijo izquierdo sin alterar el orden de las claves.
    static std::unique_ptr<Nodo> rotarDerecha(std::unique_ptr<Nodo> y){
        auto x=std::move(y->izq);
        y->izq=std::move(x->der);
        actualizar(*y);
        x->der=std::move(y);
        actualizar(*x);
        return x;
    }
    // Eleva al hijo derecho conservando el orden de búsqueda y actualiza las alturas afectadas.
    static std::unique_ptr<Nodo> rotarIzquierda(std::unique_ptr<Nodo> x){
        auto y=std::move(x->der);
        x->der=std::move(y->izq);
        actualizar(*x);
        y->izq=std::move(x);
        actualizar(*y);
        return y;
    }
    // Inserta una clave única y restaura el balance en el retorno de la recursión.
    static std::unique_ptr<Nodo> agregar(std::unique_ptr<Nodo> n,int x){
        if(!n)return std::make_unique<Nodo>(x);
        if(x<n->valor)n->izq=agregar(std::move(n->izq),x);
        else if(x>n->valor)n->der=agregar(std::move(n->der),x);
        else return n;
        actualizar(*n);
        int b=h(n->izq)-h(n->der);
        // Distingue desequilibrio izquierda-izquierda de izquierda-derecha.
        if(b>1){
            if(x>n->izq->valor)n->izq=rotarIzquierda(std::move(n->izq));
            return rotarDerecha(std::move(n));
        }
        // Distingue desequilibrio derecha-derecha de derecha-izquierda.
        if(b< -1){
            if(x<n->der->valor)n->der=rotarDerecha(std::move(n->der));
            return rotarIzquierda(std::move(n));
        }
        return n;
    }
    // Realiza un recorrido inorden sin transferir la propiedad de los nodos.
    static void recorrer(const Nodo* n,std::vector<int>& r){
        if(!n)return;
        recorrer(n->izq.get(),r);r.push_back(n->valor);recorrer(n->der.get(),r);
    }
    // Comprueba recursivamente las alturas almacenadas y el invariante AVL.
    static int validar(const Nodo* n){
        if(!n)return 0;
        int a=validar(n->izq.get()),b=validar(n->der.get());
        if(std::abs(a-b)>1||n->altura!=1+std::max(a,b))
            throw std::logic_error("AVL desbalanceado");
        return n->altura;
    }
public:
    // Sustituye la raíz por la resultante de insertar y reequilibrar.
    void insertar(int x){raiz=agregar(std::move(raiz),x);}
    // Devuelve una copia ordenada de las claves.
    std::vector<int> inorden()const{
        std::vector<int> r;recorrer(raiz.get(),r);return r;
    }
    // Devuelve la altura después de verificar el balance.
    int altura()const{return validar(raiz.get());}
};

// Salida esperada:
//   Altura AVL: 4
