// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.
#pragma once
#include <string>
// Contrato común que desacopla el publicador de las reacciones concretas.
class IObservador {
public:
    virtual ~IObservador() = default;
    // Recibe los datos del evento para ejecutar una reacción propia.
    virtual void actualizar(const std::string& evento) = 0;
};

// Salida esperada:
//   Factura 001
