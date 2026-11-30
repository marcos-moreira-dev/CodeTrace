// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp decorator_notificaciones.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Notificadores.hpp"
#include <memory>

/**
 * Cliente Decorator: añadir una etiqueta sin modificar Consola.
 *
 * La composición de unique_ptr evita copiar objetos polimórficos.
 * std::move transfiere propiedad y garantiza destrucción recursiva
 * cuando el cliente sale del ámbito (RAII). No usamos new/delete
 * manuales ni una subclase para cada combinación de etiquetas.
 */
// Compone el notificador de consola con una etiqueta sin alterar su implementación.
int main() {
    std::unique_ptr<Notificador> emisor =
        std::make_unique<Prefijo>(std::make_unique<Consola>(), "[INFO] ");
    emisor->enviar("Conexión disponible");
}

// Salida esperada:
//   [INFO] Conexión disponible
