// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Elementos.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Elementos.hpp"
#include <numeric>
#include <stdexcept>
#include <utility>

// Construye una hoja con un tamaño no negativo.
Archivo::Archivo(std::string nombre,int t):nombre_(std::move(nombre)),tamanio_(t){
    if(t<0)throw std::invalid_argument("Tamaño negativo");
}
// Devuelve la contribución de la hoja al total del árbol.
int Archivo::bytes()const{return tamanio_;}
// Inicializa un compuesto sin hijos.
Carpeta::Carpeta(std::string nombre):nombre_(std::move(nombre)){}
// Transfiere la propiedad de un componente al compuesto y rechaza hijos nulos o ciclos directos.
void Carpeta::agregar(std::unique_ptr<Elemento> e){
    if(!e||e.get()==this)throw std::invalid_argument("Ciclo directo o hijo nulo");
    hijos.push_back(std::move(e));
}
// Suma recursivamente las contribuciones de los hijos mediante el contrato común.
int Carpeta::bytes()const{
    int total=0;
    for(const auto& e:hijos)total+=e->bytes();
    return total;
}

// Salida esperada:
//   Bytes: 220
