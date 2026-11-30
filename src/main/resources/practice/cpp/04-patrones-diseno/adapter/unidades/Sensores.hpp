// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp adapter_unidades.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once

/**
 * Contrato del dominio y proveedor ajeno a la aplicación.
 *
 * La clase Adaptador almacena una REFERENCIA no propietaria a Legado:
 * su vida útil debe superar a la del adaptador. C++ no usa GC para
 * prolongar automáticamente la vida del referente.
 */
// Contrato objetivo que consume la aplicación.
struct SensorCelsius {
    virtual ~SensorCelsius() = default;
    virtual double leer() const = 0;
};

// Proveedor existente cuyo contrato emplea Fahrenheit.
class Legado {
public:
    double fahrenheit() const;
};

// Traduce la API externa al contrato del consumidor sin modificar el proveedor.
class Adaptador final : public SensorCelsius {
    const Legado& externo;
public:
    explicit Adaptador(const Legado& proveedor);
    double leer() const override;
};

// Salida esperada:
//   Celsius: 25
