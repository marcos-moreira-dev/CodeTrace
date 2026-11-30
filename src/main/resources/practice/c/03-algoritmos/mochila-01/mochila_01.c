// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra mochila_01.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
#include <stdlib.h>

/**
 * Cliente de mochila 0/1 por programación dinámica.
 *
 * Cada artículo se utiliza a lo sumo una vez. Se recorre capacidad
 * hacia atrás para evitar reutilizarlo dentro de una misma vuelta.
 * Tiempo O(n*C) y memoria O(C); seudopolinómico respecto a C.
 */
// Calcula el máximo valor de un subconjunto de artículos bajo la capacidad indicada.
static int mochila(const int *peso, const int *valor, size_t n, int capacidad) {
    if (capacidad < 0) return -1;
    // Cada posición guarda el mejor valor alcanzable sin superar esa capacidad.
    int *dp = calloc((size_t)capacidad + 1, sizeof *dp);
    if (!dp) return -1;
    for (size_t i = 0; i < n; i++) {
        if (peso[i] <= 0 || valor[i] < 0) { free(dp); return -1; }
        // Recorre capacidades en descenso para que un artículo no se utilice más de una vez.
        for (int c = capacidad; c >= peso[i]; c--) {
            int candidato = dp[c - peso[i]] + valor[i];
            if (candidato > dp[c]) dp[c] = candidato;
        }
    }
    int mejor = dp[capacidad];
    free(dp);
    return mejor;
}
// Comprueba el valor óptimo para un conjunto pequeño de artículos.
int main(void) {
    const int pesos[] = {2, 3, 4, 5}, valores[] = {3, 4, 5, 8};
    printf("Máximo=%d\n", mochila(pesos, valores, 4, 8));
    return 0;
}

// Salida esperada:
//   Máximo=12
