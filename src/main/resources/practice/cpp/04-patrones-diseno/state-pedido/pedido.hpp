// CodeTrace | Referencia: C++23
// Compilar: g++ -std=c++23 estado.cpp main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include "estado.hpp"
// El pedido posee exclusivamente su estado y lo reemplaza al avanzar.
class Pedido {
    std::unique_ptr<Estado> estado = inicial();
public:
    // Delega la decisión al estado actual y reemplaza el objeto solo si existe transición.
    void avanzar() { if (auto siguiente = estado->avanzar()) estado = std::move(siguiente); }
    // Consulta el estado por su contrato sin comprobar clases concretas.
    std::string_view nombre() const { return estado->nombre(); }
};

// Salida esperada:
//   Preparando
//   Entregado
