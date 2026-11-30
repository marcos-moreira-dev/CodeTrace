// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp estrategias.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#ifndef CODETRACE_ESTRATEGIA_HPP
#define CODETRACE_ESTRATEGIA_HPP
#include <memory>
/** Contrato polimórfico cuya vida se gestiona mediante RAII. */
class Estrategia {
public:
    virtual ~Estrategia() = default;
    // Contrato de cálculo intercambiable que utiliza el consumidor.
    virtual double total(double subtotal) const = 0;
};
// Entrega una estrategia sin descuento mediante propiedad exclusiva.
std::unique_ptr<Estrategia> normal();
// Entrega la política alternativa de descuento.
std::unique_ptr<Estrategia> descuento();
#endif

// Salida esperada:
//   100
//   85
