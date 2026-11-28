#pragma once
#include "inventario.hpp"
// El proxy aplica la autorización antes de delegar al objeto real.
class Proxy final : public Inventario {
    const Inventario& real;
    bool autorizado;
public:
    Proxy(const Inventario& real, bool autorizado) : real(real), autorizado(autorizado) {}
    std::optional<int> cantidad() const override { return autorizado ? real.cantidad() : std::nullopt; }
};
