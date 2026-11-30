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
    std::optional<int> cantidad() const override { return 12; }
};
