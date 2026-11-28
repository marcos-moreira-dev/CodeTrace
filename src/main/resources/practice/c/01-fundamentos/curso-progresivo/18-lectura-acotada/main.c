// fgets limita la lectura al tamaño del arreglo; strcspn encuentra el salto de línea.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
#include <string.h>
int main(void) {
    char nombre[16];
    FILE *archivo = tmpfile();
    if (!archivo) return 1;
    if (fputs("Ana\n", archivo) == EOF) { fclose(archivo); return 1; }
    rewind(archivo);
    if (!fgets(nombre, sizeof nombre, archivo)) { fclose(archivo); return 1; }
    nombre[strcspn(nombre, "\n")] = '\0';
    printf("Hola, %s\n", nombre);
    fclose(archivo);
}

// Salida esperada:
// Hola, Ana
