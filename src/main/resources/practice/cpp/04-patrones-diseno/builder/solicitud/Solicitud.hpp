// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Solicitud.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <string>
#include <vector>

/**
 * Producto con constructor por valores y Builder fluido.
 * El producto es independiente del estado mutable del Builder,
 * pues std::vector y std::string conservan sus propios valores.
 */
struct Solicitud {
    std::string ruta;
    std::string metodo;
    std::vector<std::string> cabeceras;
};

// Acumula opciones de construcción antes de materializar una solicitud válida.
class SolicitudBuilder{
    std::string ruta_,metodo_="GET";
    std::vector<std::string> cabeceras_;
public:
    SolicitudBuilder& ruta(std::string valor);
    SolicitudBuilder& metodo(std::string valor);
    SolicitudBuilder& cabecera(std::string texto);
    // Contrato que finaliza la construcción y devuelve el producto por valor.
    Solicitud construir()const;
};

// Salida esperada:
//   POST /facturas (1 cabecera)
