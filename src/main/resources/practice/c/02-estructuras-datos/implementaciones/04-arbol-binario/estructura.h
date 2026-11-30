// El árbol posee sus nodos y rechaza claves duplicadas.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
typedef struct Nodo { int clave; struct Nodo *izq, *der; } Nodo;
// Inserta una clave única; modifica la raíz cuando corresponde.
bool insertar(Nodo **r, int clave);
// Consulta una clave sin modificar los nodos.
bool contiene(const Nodo *r, int clave);
// Retira una clave conservando el orden de búsqueda.
bool eliminar(Nodo **r, int clave);
// Libera el árbol completo y deja su raíz nula.
void destruir(Nodo **r);
#endif
