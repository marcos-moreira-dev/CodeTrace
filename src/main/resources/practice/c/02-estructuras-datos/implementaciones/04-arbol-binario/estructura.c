// Las operaciones cuestan O(altura); el árbol degenerado puede tener altura n.
#include "estructura.h"
#include <stdlib.h>
// Busca el enlace que debe recibir la nueva hoja; el puntero doble permite modificar tanto la raíz como un hijo.
bool insertar(Nodo **r, int clave) {
    while (*r) {
        if (clave == (*r)->clave) return false;
        r = clave < (*r)->clave ? &(*r)->izq : &(*r)->der;
    }
    Nodo *p = malloc(sizeof *p);
    if (!p) return false;
    *p = (Nodo){clave, NULL, NULL}; *r = p; return true;
}
// Descarta el subárbol incompatible con el orden de búsqueda en cada comparación.
bool contiene(const Nodo *r, int clave) {
    while (r && r->clave != clave) r = clave < r->clave ? r->izq : r->der;
    return r != NULL;
}
// Retira una clave preservando el orden del árbol y actualiza el enlace al subárbol resultante.
bool eliminar(Nodo **r, int clave) {
    if (!*r) return false;
    if (clave < (*r)->clave) return eliminar(&(*r)->izq, clave);
    if (clave > (*r)->clave) return eliminar(&(*r)->der, clave);
    Nodo *p = *r;
    // Con dos hijos, sustituye la clave por su sucesor inorden y elimina ese nodo del subárbol derecho.
    if (p->izq && p->der) {
        Nodo *s = p->der;
        while (s->izq) s = s->izq;
        p->clave = s->clave;
        return eliminar(&p->der, s->clave);
    }
    *r = p->izq ? p->izq : p->der; free(p); return true;
}
// Libera primero los descendientes y después su raíz, dejando el enlace vacío.
void destruir(Nodo **r) {
    if (!*r) return;
    destruir(&(*r)->izq); destruir(&(*r)->der); free(*r); *r = NULL;
}
