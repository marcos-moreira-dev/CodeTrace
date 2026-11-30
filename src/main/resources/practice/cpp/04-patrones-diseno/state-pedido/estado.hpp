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
std::unique_ptr<Estado> inicial();
