// El cliente comprueba duplicados y eliminación de raíz con dos hijos.
// Compilar: gcc -std=c23 main.c estructura.c -o main.exe
// Ejecutar: main.exe

#include "estructura.h"
#include <assert.h>
#include <stdio.h>
// Visita izquierda, raíz y derecha para enumerar las claves en orden ascendente.
static void inorden(const Nodo *r) {
    if (!r) return;
    inorden(r->izq); printf("%d\n", r->clave); inorden(r->der);
}
// Verifica rechazo de duplicados, eliminación de una raíz con dos hijos y recorrido ordenado.
int main(void) {
    Nodo *r = NULL;
    int datos[] = {5, 2, 8, 6, 9};
    for (size_t i = 0; i < sizeof datos / sizeof datos[0]; i++) {
        if (!insertar(&r, datos[i])) { destruir(&r); return 1; }
    }
    if (insertar(&r, 5) || !contiene(r, 6) || !eliminar(&r, 5) || !eliminar(&r, 9)) {
        destruir(&r); return 1;
    }
    assert(!contiene(r, 5));
    inorden(r); destruir(&r); assert(!r);
}

// Salida esperada:
// 2
// 6
// 8
