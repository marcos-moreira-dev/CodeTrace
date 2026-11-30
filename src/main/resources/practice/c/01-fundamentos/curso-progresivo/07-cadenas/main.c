// Una cadena de C termina en el carácter nulo; este no forma parte de su longitud.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
#include <string.h>
int main(void) {
    char palabra[] = "casa";
    palabra[0] = 'm';
    printf("%s %zu\n", palabra, strlen(palabra));
    return 0;
}

// Salida esperada:
// masa 4
