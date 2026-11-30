// Un struct reúne campos de distintos tipos; un arreglo puede almacenar varios registros.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
typedef struct { const char *nombre; int cantidad; } Producto;
int main(void) {
    Producto inventario[] = {{"Pan", 5}, {"Leche", 3}};
    printf("%s: %d\n", inventario[1].nombre, inventario[1].cantidad);
    return 0;
}

// Salida esperada:
// Leche: 3
