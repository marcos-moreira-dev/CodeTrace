// Cerrar el archivo comprueba la escritura; una segunda apertura permite leer desde el inicio.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
#include <stdlib.h>
int main(void) {
    FILE *f = fopen("datos.txt", "w");
    if (!f) return EXIT_FAILURE;
    int escrito = fputs("pan\n", f);
    int cerrado = fclose(f);
    if (escrito == EOF || cerrado == EOF) return EXIT_FAILURE;
    f = fopen("datos.txt", "r");
    if (!f) return EXIT_FAILURE;
    char linea[32];
    if (!fgets(linea, sizeof linea, f)) { fclose(f); return EXIT_FAILURE; }
    fputs(linea, stdout);
    fclose(f);
    return EXIT_SUCCESS;
}

// Salida esperada:
// pan
