#pragma once
#include "inventario.hpp"
// El proxy aplica la autorización antes de delegar al objeto real.
class Proxy final : public Inventario {
    const Inventario& real;
    bool autorizado;
public:
    // Conserva una referencia al servicio real y la política de acceso del representante.
    Proxy(const Inventario& real, bool autorizado) : real(real), autorizado(autorizado) {}
    // Comprueba la autorización antes de delegar; el acceso denegado se representa por ausencia.
    std::optional<int> cantidad() const override { return autorizado ? real.cantidad() : std::nullopt; }
};
