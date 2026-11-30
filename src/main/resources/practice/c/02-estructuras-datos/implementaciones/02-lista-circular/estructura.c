// Agregar, extraer y rotar son O(1).
#include "estructura.h"
#include <stdlib.h>
// Añade el último nodo y conserva el enlace circular hacia la cabeza.
bool agregar(Circular *l, int valor) {
    Nodo *p = malloc(sizeof *p);
    if (!p) return false;
    p->valor = valor;
    p->sig = l->ultimo ? l->ultimo->sig : p;
    if (l->ultimo) l->ultimo->sig = p;
    l->ultimo = p; l->n++;
    return true;
}
// Retira el sucesor del último, que representa el primer elemento; distingue el caso de un solo nodo.
bool extraer(Circular *l, int *valor) {
    if (!l->ultimo) return false;
    Nodo *p = l->ultimo->sig;
    *valor = p->valor;
    if (p == l->ultimo) l->ultimo = NULL; else l->ultimo->sig = p->sig;
    free(p); l->n--;
    return true;
}
// Desplaza el inicio lógico una posición sin reorganizar los nodos.
void rotar(Circular *l) { if (l->ultimo) l->ultimo = l->ultimo->sig; }
// Extrae y libera los nodos hasta romper completamente el ciclo.
void destruir(Circular *l) { int x; while (extraer(l, &x)) {} }
