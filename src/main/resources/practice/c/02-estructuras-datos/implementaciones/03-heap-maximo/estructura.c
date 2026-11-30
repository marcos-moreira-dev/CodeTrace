// Subir y hundir restauran el invariante en O(log n).
#include "estructura.h"
// Reserva la siguiente posición del árbol implícito y asciende el nuevo valor hasta recuperar el orden de prioridad.
bool insertar(Heap *h, int valor) {
    if (h->n == CAPACIDAD) return false;
    size_t i = h->n++;
    while (i > 0 && h->datos[(i - 1) / 2] < valor) {
        h->datos[i] = h->datos[(i - 1) / 2]; i = (i - 1) / 2;
    }
    h->datos[i] = valor; return true;
}
// Retira el máximo y desciende el último valor por el hijo mayor hasta restaurar el invariante.
bool extraer(Heap *h, int *valor) {
    if (!h->n) return false;
    *valor = h->datos[0];
    int ultimo = h->datos[--h->n];
    if (!h->n) return true;
    size_t i = 0;
    while (2 * i + 1 < h->n) {
        // Selecciona el hijo que debe dominar al padre para mantener la propiedad de montículo máximo.
        size_t hijo = 2 * i + 1;
        if (hijo + 1 < h->n && h->datos[hijo + 1] > h->datos[hijo]) hijo++;
        if (ultimo >= h->datos[hijo]) break;
        h->datos[i] = h->datos[hijo]; i = hijo;
    }
    h->datos[i] = ultimo; return true;
}
