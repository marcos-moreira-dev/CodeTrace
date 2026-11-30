// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra main.c Observer.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.
#include <stdio.h>
#include "Observer.h"
// Reacción concreta que representa el evento en consola.
static void mostrar(const char *evento) { printf("Evento: %s\n", evento); }
// Registra el observador y publica un mensaje sin acoplar el sujeto a la presentación.
int main(void) {
    CentroEventos centro = {0};
    registrar(&centro, mostrar);
    publicar(&centro, "Factura 001");
    return 0;
}

/*
 * Salida esperada de consola (exacta para los datos del cliente):
 * Evento: Factura 001
 * Verificacion: exit code 0 y ninguna excepcion inesperada.
 */
