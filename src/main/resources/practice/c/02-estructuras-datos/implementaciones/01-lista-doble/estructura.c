// Agregar y extraer cuestan O(1); buscar por valor cuesta O(n).
#include "estructura.h"
#include <stdlib.h>
// Reserva un nodo y lo anexa al último extremo, conservando los enlaces en ambas direcciones.
bool agregar(Lista *l, int valor) {
    Nodo *p = malloc(sizeof *p);
    if (!p) return false;
    *p = (Nodo){valor, l->ultimo, NULL};
    if (l->ultimo) l->ultimo->sig = p; else l->primero = p;
    l->ultimo = p; l->n++;
    return true;
}
// Desenlaza un nodo conocido, actualiza los extremos y libera su memoria.
static void retirar(Lista *l, Nodo *p) {
    if (p->prev) p->prev->sig = p->sig; else l->primero = p->sig;
    if (p->sig) p->sig->prev = p->prev; else l->ultimo = p->prev;
    free(p); l->n--;
}
// Retira la cabeza y comunica si había un valor disponible.
bool extraer(Lista *l, int *valor) {
    if (!l->primero) return false;
    *valor = l->primero->valor;
    retirar(l, l->primero);
    return true;
}
// Busca la primera coincidencia y la retira sin romper la lista.
bool eliminar(Lista *l, int valor) {
    for (Nodo *p = l->primero; p; p = p->sig) {
        if (p->valor == valor) { retirar(l, p); return true; }
    }
    return false;
}
// Libera todos los nodos poseídos por la lista.
void destruir(Lista *l) { while (l->primero) retirar(l, l->primero); }
