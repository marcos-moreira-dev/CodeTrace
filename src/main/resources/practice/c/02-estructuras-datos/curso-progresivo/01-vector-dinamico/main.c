// realloc puede mover la reserva; conservar el puntero anterior hasta confirmar el éxito evita perder memoria.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
#include <stdlib.h>
// Demuestra la ampliación de una reserva dinámica y la conservación de sus elementos anteriores.
int main(void) {
    int *v = malloc(2 * sizeof *v);
    if (!v) return EXIT_FAILURE;
    v[0] = 3; v[1] = 5;
    // Mantiene la dirección original hasta confirmar que realloc pudo ampliar la reserva.
    int *nuevo = realloc(v, 4 * sizeof *v);
    if (!nuevo) { free(v); return EXIT_FAILURE; }
    v = nuevo;
    v[2] = 7; v[3] = 9;
    printf("%d %d\n", v[0], v[3]);
    free(v);
    return EXIT_SUCCESS;
}

// Salida esperada:
// 3 9
