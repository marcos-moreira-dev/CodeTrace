// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Familias.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <string>

/**
 * Abstract Factory: contrato para familias de Boton y Dialogo.
 * unique_ptr expresa que el cliente recibe propiedad de cada
 * producto sin encargarse de delete o conteo manual de referencias.
 */
// Contrato del primer tipo de producto.
struct Boton {
    virtual ~Boton()=default;
    virtual std::string pintar()const=0;
};
// Contrato del segundo tipo de producto.
struct Dialogo{
    virtual ~Dialogo()=default;
    virtual std::string pintar()const=0;
};
// Contrato que agrupa la creación de productos compatibles.
struct Fabrica{
    virtual ~Fabrica()=default;
    // Crea el botón de la familia y transfiere su propiedad al consumidor.
    virtual std::unique_ptr<Boton> boton()const=0;
    // Crea el diálogo perteneciente a esa misma familia.
    virtual std::unique_ptr<Dialogo> dialogo()const=0;
};
std::unique_ptr<Fabrica> fabricaClara();
std::unique_ptr<Fabrica> fabricaOscura();

// Salida esperada:
//   [ OK ] / Ventana clara
//   < OK > / Ventana oscura
