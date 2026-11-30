// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Reportes.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Reportes.hpp"
#include <stdexcept>
#include <string>

// Fija la validación y el orden de los pasos; delega los detalles de formato a las subclases.
std::string ProcesoReporte::ejecutar(const std::string& t,int total)const{
    if(t.empty()||total<0)throw std::invalid_argument("Reporte");
    return encabezado(t)+detalle(total)+pie();
}
// Ofrece un paso opcional con comportamiento predeterminado.
std::string ProcesoReporte::pie()const{return "\n";}
// Implementa la representación textual del encabezado.
std::string ReporteTexto::encabezado(const std::string& t)const{return "== "+t+" ==\n";}
// Implementa la representación legible del total.
std::string ReporteTexto::detalle(int x)const{return "Total: "+std::to_string(x);}
// Define la cabecera del formato tabular.
std::string ReporteCsv::encabezado(const std::string&)const{return "titulo,total\n";}
// Serializa el total como una fila CSV del ejemplo.
std::string ReporteCsv::detalle(int x)const{return "ventas,"+std::to_string(x);}

// Salida esperada:
//   == ventas ==
//   Total: 15
//   titulo,total
//   ventas,15
