// CodeTrace | Referencia: C++23
// Compilar: g++ -std=c++23 estado.cpp main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <string_view>
// Cada estado decide la transición; nullptr significa que no cambia.
// Contrato polimórfico de los estados que utiliza el contexto.
struct Estado {
    virtual ~Estado() = default;
    // Expone la etiqueta del estado actual.
    virtual std::string_view nombre() const = 0;
    // Determina la transición permitida por el estado concreto.
    virtual std::unique_ptr<Estado> avanzar() const = 0;
};
// Crea el estado inicial que recibe cada pedido.
std::unique_ptr<Estado> inicial();

// Salida esperada:
//   Preparando
//   Entregado
