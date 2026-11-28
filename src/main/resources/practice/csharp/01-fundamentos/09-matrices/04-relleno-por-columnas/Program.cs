// Recorrer primero columnas y luego filas cambia el orden de llenado de una
// matriz.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[,] a = new int[3, 3];
int valor = 1;
for (int c = 0; c < 3; c++)
    for (int f = 0; f < 3; f++) a[f, c] = valor++;
for (int f = 0; f < 3; f++)
    Console.WriteLine($"{a[f, 0]} {a[f, 1]} {a[f, 2]}");

// Salida esperada:
// 1 4 7
// 2 5 8
// 3 6 9
