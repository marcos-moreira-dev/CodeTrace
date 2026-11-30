// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <vector>
#include <stdexcept>
#include <numeric>
#include <utility>

/**
 * DSU: union by size + path compression, O(alfa(n)) amortizado.
 * El representante identifica una componente, no una ruta.
 */
class UnionFind{
    std::vector<int> padre,tamanio;
    int componentes_;
public:
    // Inicializa cada elemento como representante de su propio conjunto de tamaño uno.
    explicit UnionFind(int n):padre(n),tamanio(n,1),componentes_(n){
        if(n<=0)throw std::invalid_argument("n");
        std::iota(padre.begin(),padre.end(),0);
    }
    // Busca el representante y comprime el camino para acelerar consultas posteriores.
    int raiz(int x){
        if(padre.at(x)!=x)padre[x]=raiz(padre[x]);
        return padre[x];
    }
    // Fusiona conjuntos distintos enlazando la raíz del menor con la del mayor.
    bool unir(int a,int b){
        int x=raiz(a),y=raiz(b);
        if(x==y)return false;
        if(tamanio[x]<tamanio[y])std::swap(x,y);
        // Actualiza tamaño y reduce la cantidad de componentes una sola vez.
        padre[y]=x;tamanio[x]+=tamanio[y];componentes_--;
        return true;
    }
    // Determina pertenencia al mismo conjunto comparando representantes.
    bool conectados(int a,int b){return raiz(a)==raiz(b);}
    // Consulta la cantidad actual de conjuntos disjuntos.
    int componentes()const{return componentes_;}
};

// Salida esperada:
//   Componentes: 3
