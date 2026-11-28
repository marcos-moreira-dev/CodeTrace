// ultimo->sig apunta al primero; un nodo se enlaza consigo mismo.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
#include <stddef.h>
typedef struct Nodo { int valor; struct Nodo *sig; } Nodo;
typedef struct { Nodo *ultimo; size_t n; } Circular;
bool agregar(Circular *l, int valor);
bool extraer(Circular *l, int *valor);
void rotar(Circular *l);
void destruir(Circular *l);
#endif
