// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp LimitesOrdenados.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "LimitesOrdenados.hpp"
#include <cstddef>

// Reduce el intervalo de candidatos hasta encontrar la primera posición con valor mayor o igual al objetivo.
std::size_t lowerBound(const std::vector<int>& a,int x){
    std::size_t lo=0,hi=a.size();
    while(lo<hi){
        std::size_t m=lo+(hi-lo)/2;
        // Descarta la mitad cuyos valores son estrictamente menores que el objetivo.
        if(a[m]<x)lo=m+1;else hi=m;
    }
    return lo;
}
// Localiza el límite exclusivo de las coincidencias, descartando también valores iguales.
std::size_t upperBound(const std::vector<int>& a,int x){
    std::size_t lo=0,hi=a.size();
    while(lo<hi){
        std::size_t m=lo+(hi-lo)/2;
        // Conserva únicamente candidatos estrictamente mayores que el objetivo.
        if(a[m]<=x)lo=m+1;else hi=m;
    }
    return lo;
}

// Salida esperada:
//   Valor 3: [1, 4)
//   Insertar 4 en indice: 4
