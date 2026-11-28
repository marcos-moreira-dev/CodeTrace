#pragma once
#include "estado.hpp"
// El pedido posee exclusivamente su estado y lo reemplaza al avanzar.
class Pedido {
    std::unique_ptr<Estado> estado = inicial();
public:
    void avanzar() { if (auto siguiente = estado->avanzar()) estado = std::move(siguiente); }
    std::string_view nombre() const { return estado->nombre(); }
};
