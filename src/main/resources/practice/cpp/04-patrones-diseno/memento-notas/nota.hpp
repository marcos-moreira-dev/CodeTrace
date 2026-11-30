// CodeTrace | Referencia: C++23
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <string>
// Solo Nota puede crear o inspeccionar una instantánea.
// Originador que administra su estado y controla el acceso a las instantáneas.
class Nota {
    std::string texto;
public:
    // Instantánea del estado anterior, encapsulada frente al cliente.
    class Memento {
        friend class Nota;
        std::string texto;
        explicit Memento(std::string valor) : texto(std::move(valor)) {}
    };
    // Reemplaza el estado actual del originador.
    void escribir(std::string valor) { texto = std::move(valor); }
    // Captura el estado por valor para permitir una restauración posterior.
    Memento guardar() const { return Memento(texto); }
    // Recupera una instantánea válida sin exponer sus datos internos.
    void restaurar(const Memento& m) { texto = m.texto; }
    // Expone el estado actual para su consulta.
    const std::string& leer() const { return texto; }
};

// Salida esperada:
//   Comprar pan
