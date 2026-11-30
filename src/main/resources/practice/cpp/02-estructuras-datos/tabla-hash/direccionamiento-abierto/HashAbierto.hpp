// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <functional>
#include <optional>
#include <stdexcept>
#include <string>
#include <utility>
#include <vector>

/**
 * Hash por SONDEO LINEAL: capacidad fija, sin borrado ni resize.
 * Expected O(1) baja carga, peor O(n), distinto de unordered_map
 * de producción, que suele usar otra estrategia de colisiones.
 */
class HashAbierto{
    using Entrada=std::pair<std::string,int>;
    std::vector<std::optional<Entrada>> tabla;
    int cantidad_=0;
    // Reduce el hash de una clave al rango de posiciones válidas.
    std::size_t indice(const std::string& k)const{
        return std::hash<std::string>{}(k)%tabla.size();
    }
public:
    // Reserva una tabla fija de posiciones inicialmente vacías.
    explicit HashAbierto(std::size_t n):tabla(n){
        if(n==0)throw std::invalid_argument("Capacidad");
    }
    // Inserta o actualiza una asociación mediante sondeo lineal circular, con rechazo de saturación.
    void poner(const std::string& k,int v){
        auto ini=indice(k);
        for(std::size_t paso=0;paso<tabla.size();paso++){
            auto& slot=tabla[(ini+paso)%tabla.size()];
            // Aumenta el contador únicamente al añadir una clave nueva.
            if(!slot){slot=Entrada(k,v);cantidad_++;return;}
            if(slot->first==k){slot->second=v;return;}
        }
        throw std::overflow_error("Tabla llena");
    }
    // Repite el sondeo y devuelve ausencia si alcanza una posición nunca ocupada.
    std::optional<int> buscar(const std::string& k)const{
        auto ini=indice(k);
        for(std::size_t paso=0;paso<tabla.size();paso++){
            const auto& slot=tabla[(ini+paso)%tabla.size()];
            if(!slot)return std::nullopt;
            if(slot->first==k)return slot->second;
        }
        return std::nullopt;
    }
    // Cuenta asociaciones distintas almacenadas.
    int cantidad()const{return cantidad_;}
};

// Salida esperada:
//   Tabla llena controlada
