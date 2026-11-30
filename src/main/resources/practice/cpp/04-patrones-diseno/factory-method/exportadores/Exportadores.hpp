// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Exportadores.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <string>

/** Producto abstracto: el cliente depende de esta interfaz. */
struct Exportador {
    virtual ~Exportador() = default;
    // Define la operación común a los productos.
    virtual std::string exportar(const std::string& documento) const = 0;
};

/**
 * Creador GoF con método de fábrica polimórfico.
 * preparar() contiene lógica común, crear() es el punto de extensión.
 * No es la mera función fábrica que decide con un switch.
 */
class Creador {
protected:
    // Punto de extensión polimórfico para elegir un producto.
    virtual std::unique_ptr<Exportador> crear() const = 0;
public:
    virtual ~Creador() = default;
    // Expone el flujo común que consume el producto sin conocer su clase.
    std::string preparar(const std::string& documento) const;
};

// Creador concreto responsable de elegir el exportador de texto.
class CreadorTexto final : public Creador {
protected:
    std::unique_ptr<Exportador> crear() const override;
};

// Salida esperada:
//   TXT: Factura 001
