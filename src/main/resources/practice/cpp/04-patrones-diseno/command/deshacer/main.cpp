// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Comandos.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Comandos.hpp"
#include <iostream>
#include <memory>
#include <stdexcept>
#include <vector>

/**
 * Cliente Command con historial LIFO de unique_ptr<Comando>.
 *
 * El comando contiene un Editor& no propietario: el Editor debe
 * vivir más que los comandos. Un objeto puede deshacer porque
 * almacena el estado anterior, a diferencia de un callback puro.
 */
// Ejecuta comandos, conserva su propiedad en un historial LIFO y revierte el último.
int main(){
    Editor editor;
    std::vector<std::unique_ptr<Comando>> historial;
    for(const char* parte:{"Hola"," mundo"}){
        auto c=std::make_unique<AgregarTexto>(editor,parte);
        c->ejecutar();
        historial.push_back(std::move(c));
    }
    if(editor.texto()!="Hola mundo")throw std::logic_error("Command");
    historial.back()->deshacer();
    historial.pop_back();
    if(editor.texto()!="Hola")throw std::logic_error("Undo");
    std::cout<<editor.texto()<<'\n';
}

/*
 * Salida esperada de consola:
 *   Hola
 * unique_ptr libera el comando deshecho; el Editor conserva el estado anterior.
 */
