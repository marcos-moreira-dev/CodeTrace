// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp decorator_notificaciones.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <string>

/** Componente base, con destructor virtual para destrucción polimórfica. */
struct Notificador {
    virtual ~Notificador() = default;
    virtual void enviar(const std::string& mensaje) const = 0;
};

// Componente concreto que realiza la presentación base.
struct Consola final : Notificador {
    void enviar(const std::string& mensaje) const override;
};

/**
 * Decorator guarda un unique_ptr y posee el objeto envuelto.
 * Se muestra RAII: destruir el decorador destruye toda la cadena.
 */
// Decorador que conserva el contrato y posee al componente envuelto.
class Prefijo final : public Notificador {
    std::unique_ptr<Notificador> interno;
    std::string etiqueta;
public:
    // Recibe el componente y la etiqueta adicional.
    Prefijo(std::unique_ptr<Notificador> interno, std::string etiqueta);
    // Implementa la misma operación de notificación que el componente original.
    void enviar(const std::string& mensaje) const override;
};

// Salida esperada:
//   [INFO] Conexión disponible
