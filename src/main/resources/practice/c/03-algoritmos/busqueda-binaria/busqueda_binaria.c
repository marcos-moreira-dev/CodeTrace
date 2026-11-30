// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra busqueda_binaria.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
#include <stddef.h>

/**
 * Cliente de búsqueda binaria en arreglo previamente ordenado.
 *
 * La invariante mantiene el posible resultado dentro de [inicio, fin).
 * En cada iteración se descarta al menos media región activa, por eso
 * la búsqueda requiere O(log n) tiempo y O(1) memoria auxiliar.
 * No se debe aplicar sobre datos desordenados.
 */
// Busca dentro de un intervalo semiabierto, devolviendo -1 cuando no quedan candidatos.
static int buscar(const int *a, size_t n, int objetivo) {
    size_t inicio = 0, fin = n;
    while (inicio < fin) {
        size_t mitad = inicio + (fin - inicio) / 2;
        if (a[mitad] == objetivo) return (int)mitad;
        // Ajusta los límites para conservar únicamente los índices donde podría encontrarse la clave.
        if (a[mitad] < objetivo) inicio = mitad + 1;
        else fin = mitad;
    }
    return -1;
}
// Demuestra la búsqueda de una clave conocida en un arreglo ordenado.
int main(void) {
    const int datos[] = {2, 5, 8, 12, 21, 34};
    printf("Índice=%d\n", buscar(datos, sizeof datos / sizeof datos[0], 12));
    return 0;
}

// Salida esperada:
//   Índice=3
