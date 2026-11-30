// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Familias.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Familias.hpp"
#include <iostream>
#include <stdexcept>
#include <string>

/**
 * Cliente Abstract Factory: obtener DOS productos de una familia.
 *
 * No seleccionamos clases concretas de botón y diálogo desde este
 * archivo, sino una fábrica coherente. El cliente adquiere y suelta
 * los productos mediante RAII; no se necesitan vistas reales.
 */
// Consume los dos productos mediante la fábrica abstracta, sin conocer las variantes concretas.
std::string pantalla(const Fabrica& f){
    return f.boton()->pintar()+" / "+f.dialogo()->pintar();
}
// Compara las familias clara y oscura utilizando el mismo consumidor.
int main(){
    auto claro=fabricaClara(),oscuro=fabricaOscura();
    auto a=pantalla(*claro),b=pantalla(*oscuro);
    if(a==b||a.find("clara")==std::string::npos ||
        b.find("oscura")==std::string::npos)throw std::logic_error("Familias");
    std::cout<<a<<'\n'<<b<<'\n';
}

/*
 * Salida esperada de consola (dos líneas):
 *   [ OK ] / Ventana clara
 *   < OK > / Ventana oscura
 * La fábrica y los dos productos se liberan mediante RAII.
 */
