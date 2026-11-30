// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp decorator_notificaciones.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Notificadores.hpp"
#include <iostream>
#include <stdexcept>
#include <utility>

// Presenta el mensaje base sin añadir responsabilidades de decoración.
void Consola::enviar(const std::string& m) const { std::cout << m << '\n'; }

// Transfiere la propiedad del componente al envoltorio y garantiza que pueda delegar.
Prefijo::Prefijo(std::unique_ptr<Notificador> n, std::string texto)
    : interno(std::move(n)), etiqueta(std::move(texto)) {
    if (!interno) throw std::invalid_argument("Notificador interno nulo");
}
// Añade la etiqueta antes de delegar el envío al componente interno.
void Prefijo::enviar(const std::string& m) const {
    interno->enviar(etiqueta + m);
}

// Salida esperada:
//   [INFO] Conexión disponible
