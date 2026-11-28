// Where conserva los elementos que cumplen el predicado.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] datos = { 1, 2, 3, 4 };
var pares = datos.Where(n => n % 2 == 0);
Console.WriteLine(string.Join(", ", pares));

// Salida esperada:
// 2, 4
