// El especificador de formato debe corresponder con el tipo de cada argumento.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    int unidades = 3;
    double precio = 2.5;
    printf("Total: %.2f\n", unidades * precio);
    return 0;
}

// Salida esperada:
// Total: 7.50
