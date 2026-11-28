// Las operaciones cuestan O(altura); el árbol degenerado puede tener altura n.
#include "estructura.h"
#include <stdlib.h>
bool insertar(Nodo **r, int clave) {
    while (*r) {
        if (clave == (*r)->clave) return false;
        r = clave < (*r)->clave ? &(*r)->izq : &(*r)->der;
    }
    Nodo *p = malloc(sizeof *p);
    if (!p) return false;
    *p = (Nodo){clave, NULL, NULL}; *r = p; return true;
}
bool contiene(const Nodo *r, int clave) {
    while (r && r->clave != clave) r = clave < r->clave ? r->izq : r->der;
    return r != NULL;
}
bool eliminar(Nodo **r, int clave) {
    if (!*r) return false;
    if (clave < (*r)->clave) return eliminar(&(*r)->izq, clave);
    if (clave > (*r)->clave) return eliminar(&(*r)->der, clave);
    Nodo *p = *r;
    if (p->izq && p->der) {
        Nodo *s = p->der;
        while (s->izq) s = s->izq;
        p->clave = s->clave;
        return eliminar(&p->der, s->clave);
    }
    *r = p->izq ? p->izq : p->der; free(p); return true;
}
void destruir(Nodo **r) {
    if (!*r) return;
    destruir(&(*r)->izq); destruir(&(*r)->der); free(*r); *r = NULL;
}
