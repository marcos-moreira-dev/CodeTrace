// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Reportes.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <string>

/**
 * Template Method: un método NO virtual fija el orden de los pasos,
 * mientras los pasos protegidos sí son virtuales. Evita mezclar
 * herencia del algoritmo con el comportamiento recibido de Strategy.
 */
class ProcesoReporte{
public:
    virtual ~ProcesoReporte()=default;
    // Método plantilla no virtual que establece la secuencia del algoritmo.
    std::string ejecutar(const std::string& titulo,int total)const;
protected:
    // Paso obligatorio que cada variante implementa.
    virtual std::string encabezado(const std::string& titulo)const=0;
    // Paso obligatorio para representar el dato del reporte.
    virtual std::string detalle(int total)const=0;
    // Paso opcional con implementación común.
    virtual std::string pie()const;
};
// Variante concreta de presentación textual.
class ReporteTexto final:public ProcesoReporte{
protected:
    std::string encabezado(const std::string& titulo)const override;
    std::string detalle(int total)const override;
};
// Variante concreta de presentación tabular.
class ReporteCsv final:public ProcesoReporte{
protected:
    std::string encabezado(const std::string& titulo)const override;
    std::string detalle(int total)const override;
};

// Salida esperada:
//   == ventas ==
//   Total: 15
//   titulo,total
//   ventas,15
