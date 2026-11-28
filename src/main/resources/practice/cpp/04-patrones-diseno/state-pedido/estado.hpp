#pragma once
#include <memory>
#include <string_view>
// Cada estado decide la transición; nullptr significa que no cambia.
struct Estado {
    virtual ~Estado() = default;
    virtual std::string_view nombre() const = 0;
    virtual std::unique_ptr<Estado> avanzar() const = 0;
};
std::unique_ptr<Estado> inicial();
