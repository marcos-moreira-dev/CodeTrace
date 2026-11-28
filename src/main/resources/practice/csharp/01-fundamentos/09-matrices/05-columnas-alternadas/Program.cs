// Alternar el sentido de recorrido según la paridad de la columna produce un
// zigzag.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[,] a = new int[3, 3];
int valor = 1;
for (int c = 0; c < 3; c++)
    for (int i = 0; i < 3; i++)
    {
        int f = c % 2 == 0 ? i : 2 - i;
        a[f, c] = valor++;
    }
for (int f = 0; f < 3; f++)
    Console.WriteLine($"{a[f, 0]} {a[f, 1]} {a[f, 2]}");

// Salida esperada:
// 1 6 7
// 2 5 8
// 3 4 9
