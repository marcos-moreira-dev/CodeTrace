// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra BusquedaBinaria.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
// Reduce un intervalo cerrado de candidatos en un arreglo ordenado.
int buscar(const int datos[], int n, int objetivo) {
    int izquierda = 0, derecha = n - 1;
    while (izquierda <= derecha) {
        int medio = izquierda + (derecha - izquierda) / 2;
        if (datos[medio] == objetivo) return medio;
        // Descarta la mitad incompatible con el orden de las claves.
        if (datos[medio] < objetivo) izquierda = medio + 1;
        else derecha = medio - 1;
    }
    return -1;
}
// Comprueba el índice de una clave presente.
int main(void) {
    const int datos[] = { 2, 4, 8, 12, 16 };
    printf("Índice: %d\n", buscar(datos, 5, 12));
    return 0;
}

// Salida esperada:
//   Índice: 3
