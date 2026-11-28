// El árbol posee sus nodos y rechaza claves duplicadas.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
typedef struct Nodo { int clave; struct Nodo *izq, *der; } Nodo;
bool insertar(Nodo **r, int clave);
bool contiene(const Nodo *r, int clave);
bool eliminar(Nodo **r, int clave);
void destruir(Nodo **r);
#endif
