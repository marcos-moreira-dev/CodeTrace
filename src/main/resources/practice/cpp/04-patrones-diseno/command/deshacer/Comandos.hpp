// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Comandos.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <optional>
#include <string>

/**
 * Command: una petición reversible como objeto.
 * Editor es el receptor; Comando encapsula la operación y undo.
 */
// Contrato de una acción reversible.
struct Comando{
    virtual ~Comando()=default;
    virtual void ejecutar()=0;
    virtual void deshacer()=0;
};
// Receptor responsable de conservar y modificar el documento.
class Editor{
    std::string texto_;
public:
    void agregar(const std::string& parte);
    void restaurar(std::string anterior);
    const std::string& texto()const;
};
// Comando concreto que conserva los datos de la operación y su estado previo.
class AgregarTexto final:public Comando{
    Editor& receptor;
    std::string parte;
    std::optional<std::string> anterior;
public:
    AgregarTexto(Editor& receptor,std::string parte);
    void ejecutar()override;
    void deshacer()override;
};

// Salida esperada:
//   Hola
