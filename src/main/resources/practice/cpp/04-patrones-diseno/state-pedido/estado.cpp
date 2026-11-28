#include "estado.hpp"
namespace {
struct Entregado final : Estado {
    std::string_view nombre() const override { return "Entregado"; }
    std::unique_ptr<Estado> avanzar() const override { return nullptr; }
};
struct Preparando final : Estado {
    std::string_view nombre() const override { return "Preparando"; }
    std::unique_ptr<Estado> avanzar() const override { return std::make_unique<Entregado>(); }
};
}
std::unique_ptr<Estado> inicial() { return std::make_unique<Preparando>(); }
