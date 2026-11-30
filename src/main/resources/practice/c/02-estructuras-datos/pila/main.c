// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra main.c pila.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "pila.h"
#include <stdio.h>
#include <stdlib.h>

/**
 * Cliente de una pila LIFO en C: la última entrada sale primero.
 *
 * Los archivos .h publican el contrato; pila.c es dueño de la memoria
 * y oculta el contenido de struct Pila. main.c solo utiliza la API.
 * El diseño hace visible la propiedad de recursos y la compilación
 * de varias unidades de traducción, sin MVC artificial.
 *
 */
// Crea una pila mediante su API opaca, verifica el orden LIFO y libera los recursos.
int main(void) {
    Pila *pila = pila_crear(3);
    if (!pila) return EXIT_FAILURE;
    pila_insertar(pila, 10);
    pila_insertar(pila, 20);
    int valor = 0;
    while (pila_extraer(pila, &valor)) printf("%d\n", valor);
    pila_destruir(pila);
    return EXIT_SUCCESS;
}

/*
 * Salida esperada de consola (exacta para los datos del cliente):
 * 20
 * 10
 * Verificacion: exit code 0 y ninguna excepcion inesperada.
 */
