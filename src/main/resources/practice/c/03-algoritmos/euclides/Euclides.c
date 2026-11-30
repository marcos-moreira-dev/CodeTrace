// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra Euclides.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
// Calcula el máximo común divisor mediante restos sucesivos.
unsigned mcd(unsigned a, unsigned b) {
    while (b != 0) {
        // Reemplazar los operandos por divisor y resto conserva sus divisores comunes.
        unsigned resto = a % b;
        a = b; b = resto;
    }
    return a;
}
// Comprueba el máximo común divisor de 48 y 18.
int main(void) {
    printf("MCD: %u\n", mcd(48, 18));
    return 0;
}

// Salida esperada:
//   MCD: 6
