// malloc reserva memoria; cada reserva satisfactoria debe liberarse una sola vez.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
#include <stdlib.h>
int main(void) {
    int *datos = malloc(3 * sizeof *datos);
    if (!datos) return EXIT_FAILURE;
    for (int i = 0; i < 3; ++i) datos[i] = i * i;
    printf("%d\n", datos[2]);
    free(datos);
    return EXIT_SUCCESS;
}

// Salida esperada:
// 4
