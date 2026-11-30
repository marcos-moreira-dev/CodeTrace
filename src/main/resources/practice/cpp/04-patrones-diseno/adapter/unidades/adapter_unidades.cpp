// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp adapter_unidades.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Sensores.hpp"

/** Transformación de la API externa a la unidad requerida. */
double Legado::fahrenheit() const { return 77.0; }
// Vincula el adaptador con un proveedor que debe sobrevivir a su referencia.
Adaptador::Adaptador(const Legado& proveedor) : externo(proveedor) {}
// Convierte la lectura del proveedor a Celsius y satisface la interfaz objetivo.
double Adaptador::leer() const { return (externo.fahrenheit() - 32.0) * 5.0 / 9.0; }

// Salida esperada:
//   Celsius: 25
