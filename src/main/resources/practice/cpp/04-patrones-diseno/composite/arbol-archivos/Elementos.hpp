// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Elementos.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <memory>
#include <string>
#include <vector>

/**
 * Composite: hojas y grupos implementan bytes().
 * La carpeta posee sus hijos mediante unique_ptr<Elemento>.
 */
// Contrato común para consultar el tamaño de una hoja o un subárbol.
class Elemento {
public:
    virtual ~Elemento()=default;
    virtual int bytes()const=0;
};
// Hoja que conserva el tamaño individual.
class Archivo final:public Elemento{
    std::string nombre_;
    int tamanio_;
public:
    Archivo(std::string nombre,int tamanio);
    int bytes()const override;
};
// Compuesto propietario de sus hijos, que pueden ser hojas u otros compuestos.
class Carpeta final:public Elemento{
    std::string nombre_;
    std::vector<std::unique_ptr<Elemento>> hijos;
public:
    explicit Carpeta(std::string nombre);
    void agregar(std::unique_ptr<Elemento> hijo);
    int bytes()const override;
};

// Salida esperada:
//   Bytes: 220
