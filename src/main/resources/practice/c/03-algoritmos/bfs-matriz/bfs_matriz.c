// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra bfs_matriz.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>

/**
 * Cliente de BFS sobre matriz de adyacencia.
 *
 * Los vértices son índices 0..4. Una cola FIFO descubre cada vértice
 * una sola vez. Con una MATRIZ se revisan V posibles vecinos por cada
 * nodo: O(V²) tiempo y O(V) memoria, no O(V+E) como con listas.
 * Esta diferencia ilustra cómo la estructura condiciona el algoritmo.
 */
enum { V = 5 };
// Explora por niveles utilizando una cola FIFO y una matriz de adyacencia de tamaño fijo.
static void bfs(const int g[V][V], int origen) {
    int cola[V], visto[V] = {0};
    int inicio = 0, fin = 0;
    visto[origen] = 1;
    cola[fin++] = origen;
    while (inicio < fin) {
        int actual = cola[inicio++];
        printf("%d ", actual);
        for (int i = 0; i < V; i++) {
            if (g[actual][i] && !visto[i]) {
                // Marca al descubrir para garantizar que cada vértice se encole como máximo una vez.
                visto[i] = 1;
                cola[fin++] = i;
            }
        }
    }
}
// Construye un grafo dirigido y muestra los vértices alcanzables desde el origen.
int main(void) {
    const int grafo[V][V] = {
        {0,1,1,0,0}, {0,0,0,1,0}, {0,0,0,0,1},
        {0,0,0,0,0}, {0,0,0,0,0}
    };
    bfs(grafo, 0);
    putchar('\n');
    return 0;
}

// Salida esperada:
//   0 1 2 3 4
