#include "estado.hpp"
namespace {
// Estado terminal del pedido.
struct Entregado final : Estado {
    std::string_view nombre() const override { return "Entregado"; }
    // Indica que no existe una transición posterior desde el estado terminal.
    std::unique_ptr<Estado> avanzar() const override { return nullptr; }
};
// Estado inicial que define su transición al estado entregado.
struct Preparando final : Estado {
    std::string_view nombre() const override { return "Preparando"; }
    // Construye el siguiente estado y transfiere su propiedad al contexto.
    std::unique_ptr<Estado> avanzar() const override { return std::make_unique<Entregado>(); }
};
}
// Crea el estado inicial de un nuevo pedido.
std::unique_ptr<Estado> inicial() { return std::make_unique<Preparando>(); }
