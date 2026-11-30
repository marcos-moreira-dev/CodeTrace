// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp InsercionBinaria.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "InsercionBinaria.hpp"
#include <cstddef>

// Amplía un prefijo ordenado localizando la posición de inserción por búsqueda binaria.
void insercionBinaria(std::vector<int>& a){
    for(std::size_t i=1;i<a.size();i++){
        int clave=a[i];
        std::size_t lo=0,hi=i;
        while(lo<hi){
            std::size_t m=lo+(hi-lo)/2;
            // Busca después de las claves iguales para mantener su orden relativo.
            if(a[m]<=clave)lo=m+1;
            else hi=m;
        }
        // Desplaza los elementos hasta abrir el hueco; este costo sigue siendo lineal por inserción.
        for(std::size_t j=i;j>lo;j--)a[j]=a[j-1];
        a[lo]=clave;
    }
}

// Salida esperada:
//   Insercion binaria: [1, 2, 3, 3, 5]
