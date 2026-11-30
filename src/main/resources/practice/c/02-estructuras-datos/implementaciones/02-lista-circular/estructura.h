// ultimo->sig apunta al primero; un nodo se enlaza consigo mismo.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
#include <stddef.h>
typedef struct Nodo { int valor; struct Nodo *sig; } Nodo;
typedef struct { Nodo *ultimo; size_t n; } Circular;
// Anexa un valor y conserva el ciclo.
bool agregar(Circular *l, int valor);
// Retira el primero y devuelve su valor mediante el parámetro de salida.
bool extraer(Circular *l, int *valor);
// Cambia la cabeza lógica conservando los enlaces.
void rotar(Circular *l);
// Libera todos los nodos del ciclo.
void destruir(Circular *l);
#endif
