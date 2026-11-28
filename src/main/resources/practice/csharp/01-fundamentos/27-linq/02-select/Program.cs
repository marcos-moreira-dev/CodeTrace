// Select transforma cada elemento mediante una función.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] datos = { 1, 2, 3 };
var cuadrados = datos.Select(n => n * n);
Console.WriteLine(string.Join(", ", cuadrados));

// Salida esperada:
// 1, 4, 9
