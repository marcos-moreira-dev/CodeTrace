// Los dos índices seleccionan fila y columna; la diagonal principal cumple fila == columna.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    int matriz[3][3] = {{1,2,3},{4,5,6},{7,8,9}};
    int suma = 0;
    for (size_t i = 0; i < 3; ++i) suma += matriz[i][i];
    printf("%d\n", suma);
    return 0;
}

// Salida esperada:
// 15
