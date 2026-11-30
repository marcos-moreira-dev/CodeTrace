// Un arreglo de arreglos permite filas de distintas longitudes.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[][] filas = { new[] { 1, 2 }, new[] { 3 } };
Console.WriteLine(filas[0].Length);
Console.WriteLine(filas[1].Length);

// Salida esperada:
// 2
// 1
