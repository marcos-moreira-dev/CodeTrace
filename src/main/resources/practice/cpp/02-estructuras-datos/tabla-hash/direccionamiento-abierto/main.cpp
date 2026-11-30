// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "HashAbierto.hpp"
#include <iostream>
#include <stdexcept>

/**
 * Cliente hash abierto: colisiones en dos casillas, actualización,
 * inexistencia y saturación. C++ optional indica claramente ausencia
 * y evita devolver -1 cuando -1 podría ser un valor legítimo.
 *
 * Borrar requeriría tombstones para no romper el sondeo.
 */
// Comprueba actualización, ausencia y rechazo de una tercera clave cuando las dos celdas están ocupadas.
int main(){
    HashAbierto t(2);
    t.poner("A",1);t.poner("B",2);t.poner("A",3);
    if(t.buscar("A")!=3||t.buscar("B")!=2||
       t.buscar("Z").has_value()||t.cantidad()!=2)
        throw std::logic_error("Hash");
    try{t.poner("C",4);throw std::logic_error("Se aceptó tabla llena");}
    catch(const std::overflow_error&){std::cout<<"Tabla llena controlada\n";}
}

// Salida esperada:
//   Tabla llena controlada
