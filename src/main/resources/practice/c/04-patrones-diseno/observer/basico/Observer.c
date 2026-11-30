// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra Observer.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
// Contrato funcional de una reacción a un valor publicado.
typedef void (*Observador)(int);
// Entrega el dato al callback recibido, si existe.
void informar(int nuevoValor, Observador callback) {
    if (callback != NULL) callback(nuevoValor);
}
// Implementa una reacción concreta de presentación.
void consola(int valor) { printf("Cambio: %d\n", valor); }
// Conecta la reacción de consola con la operación de notificación.
int main(void) {
    informar(42, consola);
    return 0;
}

// Salida esperada:
//   Cambio: 42
