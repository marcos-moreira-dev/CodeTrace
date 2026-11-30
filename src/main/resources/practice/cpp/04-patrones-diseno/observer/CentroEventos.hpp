// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.
#pragma once
#include "IObservador.hpp"
#include <string>
#include <vector>
// Sujeto observable que conserva referencias no propietarias a suscriptores que deben seguir vivos durante las publicaciones.
class CentroEventos {
    std::vector<IObservador*> observadores_;
public:
    // Registra un observador para notificaciones posteriores.
    void registrar(IObservador& o) { observadores_.push_back(&o); }
    // Distribuye el evento sincrónicamente mediante el contrato de cada observador.
    void publicar(const std::string& evento) {
        for (auto* o : observadores_) o->actualizar(evento);
    }
};

// Salida esperada:
//   Factura 001
