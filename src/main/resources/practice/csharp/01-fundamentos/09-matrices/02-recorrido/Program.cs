// GetLength devuelve el tamaño de la dimensión indicada.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[,] matriz = { { 1, 2 }, { 3, 4 } };
for (int f = 0; f < matriz.GetLength(0); f++)
    for (int c = 0; c < matriz.GetLength(1); c++)
        Console.WriteLine(matriz[f, c]);

// Salida esperada:
// 1
// 2
// 3
// 4
