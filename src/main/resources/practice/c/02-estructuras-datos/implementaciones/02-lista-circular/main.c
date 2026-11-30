// El cliente comprueba rotación, extracción y transición a lista vacía.
// Compilar: gcc -std=c23 main.c estructura.c -o main.exe
// Ejecutar: main.exe

#include "estructura.h"
#include <assert.h>
#include <stdio.h>
// Verifica la rotación, el autoenlace de un nodo y la extracción hasta quedar vacía.
int main(void) {
    Circular l = {0}; int x;
    rotar(&l); if (extraer(&l, &x)) return 1;
    if (!agregar(&l, 1)) return 1;
    assert(l.ultimo->sig == l.ultimo);
    if (!agregar(&l, 2) || !agregar(&l, 3)) { destruir(&l); return 1; }
    rotar(&l);
    while (extraer(&l, &x)) printf("%d\n", x);
    assert(!l.ultimo && l.n == 0);
    destruir(&l);
}

// Salida esperada:
// 2
// 3
// 1
