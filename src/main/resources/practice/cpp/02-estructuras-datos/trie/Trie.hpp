// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <map>
#include <memory>
#include <string_view>

/**
 * Trie por caracteres, cada nodo posee hijos vía unique_ptr.
 * Insertar/consulta O(L) para L caracteres (std::map agrega
 * factor log del alfabeto). No compara palabras completas
 * en cada nodo como un BST de strings.
 */
class Trie{
    // Representa un prefijo mediante hijos por carácter y una marca de fin de palabra.
    struct Nodo{
        std::map<char,std::unique_ptr<Nodo>> hijos;
        bool final=false;
    };
    Nodo raiz;
    // Sigue los caracteres de un prefijo y devuelve ausencia si falta algún enlace.
    const Nodo* nodo(std::string_view texto)const{
        auto n=&raiz;
        for(char c:texto){
            const auto it=n->hijos.find(c);
            if(it==n->hijos.end())return nullptr;
            n=it->second.get();
        }
        return n;
    }
public:
    // Reutiliza los prefijos existentes y crea únicamente las ramas necesarias.
    void insertar(std::string_view palabra){
        auto n=&raiz;
        for(char c:palabra){
            auto& hijo=n->hijos[c];
            if(!hijo)hijo=std::make_unique<Nodo>();
            n=hijo.get();
        }
        // Marca una palabra completa sin eliminar posibles extensiones.
        n->final=true;
    }
    // Distingue una palabra registrada de un prefijo no terminal.
    bool contiene(std::string_view palabra)const{
        auto n=nodo(palabra);return n&&n->final;
    }
    // Comprueba que existe un camino para todos los caracteres indicados.
    bool prefijo(std::string_view texto)const{return nodo(texto)!=nullptr;}
};

// Salida esperada:
//   Trie de prefijos OK
