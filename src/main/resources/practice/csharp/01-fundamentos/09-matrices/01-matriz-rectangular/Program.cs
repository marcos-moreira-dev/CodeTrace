// Un arreglo rectangular usa un índice por dimensión.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[,] matriz = { { 1, 2 }, { 3, 4 } };
Console.WriteLine(matriz[1, 0]);
Console.WriteLine(matriz.GetLength(1));

// Salida esperada:
// 3
// 2
