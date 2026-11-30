// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Reportes.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Reportes.hpp"
#include <iostream>
#include <stdexcept>
#include <string>

/**
 * Cliente Template Method: la secuencia de validación y formato
 * permanece fija, pero la subclase implementa encabezado/detalle.
 * En C++ el método plantilla no es virtual; los puntos de
 * variación sí, y poseen un destructor virtual para polimorfismo.
 */
// Comprueba que dos formatos utilizan la misma secuencia de generación y validación.
int main(){
    ReporteTexto texto;
    ReporteCsv csv;
    const ProcesoReporte& a=texto,&b=csv;
    if(a.ejecutar("ventas",15).find("Total: 15")==std::string::npos||
       b.ejecutar("ventas",15).find("ventas,15")==std::string::npos)
        throw std::logic_error("Reportes");
    std::cout<<a.ejecutar("ventas",15)<<b.ejecutar("ventas",15);
}

/*
 * Salida esperada de consola (cuatro líneas):
 *   == ventas ==
 *   Total: 15
 *   titulo,total
 *   ventas,15
 * El método plantilla fija validación y pasos; las subclases aportan el formato.
 */
