// CodeTrace | Referencia: C++23
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <optional>
// Contrato común del servicio real y su representante.
struct Inventario {
    virtual ~Inventario() = default;
    // Consulta la cantidad y permite representar ausencia de acceso mediante optional.
    virtual std::optional<int> cantidad() const = 0;
};
// Servicio concreto que posee la implementación de consulta.
class Real final : public Inventario {
public:
    // Devuelve la cantidad disponible del servicio real.
    std::optional<int> cantidad() const override { return 12; }
};

// Salida esperada:
//   -1
//   12
