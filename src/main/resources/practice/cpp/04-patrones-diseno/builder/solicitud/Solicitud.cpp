// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Solicitud.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Solicitud.hpp"
#include <stdexcept>
#include <utility>

// Configura el destino del producto pendiente y devuelve el constructor para encadenar opciones.
SolicitudBuilder& SolicitudBuilder::ruta(std::string v){
    ruta_=std::move(v);return *this;
}
// Configura el método de la solicitud.
SolicitudBuilder& SolicitudBuilder::metodo(std::string v){
    metodo_=std::move(v);return *this;
}
// Acumula una cabecera sin construir todavía el producto.
SolicitudBuilder& SolicitudBuilder::cabecera(std::string v){
    cabeceras_.push_back(std::move(v));return *this;
}
// Valida las opciones y devuelve un producto independiente por valor.
Solicitud SolicitudBuilder::construir()const{
    if(ruta_.empty()||ruta_.front()!='/'||metodo_.empty())
        throw std::logic_error("Solicitud inválida");
    return {ruta_,metodo_,cabeceras_};
}

// Salida esperada:
//   POST /facturas (1 cabecera)
