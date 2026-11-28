#pragma once
#include <string>
// Solo Nota puede crear o inspeccionar una instantánea.
class Nota {
    std::string texto;
public:
    class Memento {
        friend class Nota;
        std::string texto;
        explicit Memento(std::string valor) : texto(std::move(valor)) {}
    };
    void escribir(std::string valor) { texto = std::move(valor); }
    Memento guardar() const { return Memento(texto); }
    void restaurar(const Memento& m) { texto = m.texto; }
    const std::string& leer() const { return texto; }
};
