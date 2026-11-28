// RemoveAll modifica la lista eliminando los elementos que cumplen el predicado.
// Compilar: dotnet build
// Ejecutar: dotnet run

var temperaturas = new List<int> { -4, 7, -2, 0, 9 };
temperaturas.RemoveAll(n => n < 0);
Console.WriteLine(string.Join(", ", temperaturas));

// Salida esperada:
// 7, 0, 9
