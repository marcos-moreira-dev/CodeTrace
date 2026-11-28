// Agregar, extraer y rotar son O(1).
#include "estructura.h"
#include <stdlib.h>
bool agregar(Circular *l, int valor) {
    Nodo *p = malloc(sizeof *p);
    if (!p) return false;
    p->valor = valor;
    p->sig = l->ultimo ? l->ultimo->sig : p;
    if (l->ultimo) l->ultimo->sig = p;
    l->ultimo = p; l->n++;
    return true;
}
bool extraer(Circular *l, int *valor) {
    if (!l->ultimo) return false;
    Nodo *p = l->ultimo->sig;
    *valor = p->valor;
    if (p == l->ultimo) l->ultimo = NULL; else l->ultimo->sig = p->sig;
    free(p); l->n--;
    return true;
}
void rotar(Circular *l) { if (l->ultimo) l->ultimo = l->ultimo->sig; }
void destruir(Circular *l) { int x; while (extraer(l, &x)) {} }
