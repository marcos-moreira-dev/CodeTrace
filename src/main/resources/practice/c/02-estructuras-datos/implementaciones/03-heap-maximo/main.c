// El cliente verifica capacidad, duplicados, negativos y extracción ordenada.
// Compilar: gcc -std=c23 main.c estructura.c -o main.exe
// Ejecutar: main.exe

#include "estructura.h"
#include <assert.h>
#include <stdio.h>
// Comprueba la capacidad fija y la extracción descendente, incluidos valores negativos y repetidos.
int main(void) {
    Heap h = {0}; int x;
    if (extraer(&h, &x)) return 1;
    int datos[] = {3, -2, 9, 9, 1};
    for (size_t i = 0; i < CAPACIDAD; i++) if (!insertar(&h, datos[i])) return 1;
    if (insertar(&h, 10)) return 1;
    while (extraer(&h, &x)) printf("%d\n", x);
    assert(h.n == 0);
}

// Salida esperada:
// 9
// 9
// 3
// 1
// -2
