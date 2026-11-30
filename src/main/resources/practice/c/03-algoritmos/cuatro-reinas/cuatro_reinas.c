// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra cuatro_reinas.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
#include <stdlib.h>

/**
 * Cliente de backtracking: problema de las cuatro reinas.
 *
 * Cada fila prueba columnas sin amenaza por columna o diagonal.
 * Se construye un estado parcial y se descarta una rama tan pronto
 * deja de ser válida. La cantidad de candidatos es combinatoria.
 * La memoria adicional depende de la profundidad de recursión O(n).
 */
enum { N = 4 };
static int columnas[N], soluciones;
// Comprueba que la nueva posición no comparte columna ni diagonal con las reinas anteriores.
static int valido(int fila, int col) {
    for (int f = 0; f < fila; f++) {
        if (columnas[f] == col || abs(columnas[f] - col) == fila - f) return 0;
    }
    return 1;
}
// Explora las columnas válidas de una fila y retrocede al terminar cada rama.
static void resolver(int fila) {
    // Una configuración completa satisface todas las restricciones y se contabiliza una vez.
    if (fila == N) {
        soluciones++;
        for (int f = 0; f < N; f++) printf("%d ", columnas[f]);
        putchar('\n');
        return;
    }
    for (int c = 0; c < N; c++) {
        if (valido(fila, c)) {
            columnas[fila] = c;
            // Explora el siguiente nivel; al retornar, otra columna puede sustituir la elección actual.
            resolver(fila + 1);
        }
    }
}
// Enumera las configuraciones válidas y presenta su cantidad total.
int main(void) {
    resolver(0);
    printf("Soluciones=%d\n", soluciones);
    return 0;
}

// Salida esperada:
//   1 3 0 2 
//   2 0 3 1 
//   Soluciones=2
