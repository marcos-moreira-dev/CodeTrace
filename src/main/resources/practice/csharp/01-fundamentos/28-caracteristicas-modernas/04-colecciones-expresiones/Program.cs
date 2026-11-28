// Una expresión de colección usa el tipo de destino; .. incorpora los elementos de otra colección.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] inicial = [2, 4];
int[] completa = [1, ..inicial, 6];
Console.WriteLine(string.Join(", ", completa));

// Salida esperada:
// 1, 2, 4, 6
