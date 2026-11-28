// sizeof calcula bytes; el cociente entre tamaños obtiene la longitud de un arreglo real, no de un puntero.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    int datos[] = {3, 7, 2, 8};
    size_t n = sizeof datos / sizeof datos[0];
    int mayor = datos[0];
    for (size_t i = 1; i < n; ++i)
        if (datos[i] > mayor) mayor = datos[i];
    printf("%zu %d\n", n, mayor);
    return 0;
}

// Salida esperada:
// 4 8
