// El cliente comprueba eliminación central y transición a lista vacía.
// Compilar: gcc -std=c23 main.c estructura.c -o main.exe
// Ejecutar: main.exe

#include "estructura.h"
#include <assert.h>
#include <stdio.h>
// Verifica el borrado de un nodo interior, los enlaces de sus vecinos y la transición al estado vacío.
int main(void) {
    Lista l = {0}; int x;
    if (extraer(&l, &x)) return 1;
    if (!agregar(&l, 2) || !agregar(&l, 5) || !agregar(&l, 8)) { destruir(&l); return 1; }
    if (!eliminar(&l, 5)) { destruir(&l); return 1; }
    assert(l.primero->sig == l.ultimo && l.ultimo->prev == l.primero);
    while (extraer(&l, &x)) printf("%d\n", x);
    assert(!l.primero && !l.ultimo && l.n == 0);
    destruir(&l);
}

// Salida esperada:
// 2
// 8
