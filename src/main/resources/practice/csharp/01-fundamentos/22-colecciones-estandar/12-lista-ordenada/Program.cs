// Sort modifica la lista y ordena sus elementos.
// Compilar: dotnet build
// Ejecutar: dotnet run

var medidas = new List<int> { 13, 4, 9, 4 };
medidas.Sort();
Console.WriteLine(string.Join(", ", medidas));

// Salida esperada:
// 4, 4, 9, 13
