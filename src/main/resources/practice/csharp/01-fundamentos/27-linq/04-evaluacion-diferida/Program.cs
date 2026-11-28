// La consulta diferida se evalúa al enumerarse, no al declararse.
// Compilar: dotnet build
// Ejecutar: dotnet run

var datos = new List<int> { 1, 2 };
var pares = datos.Where(n => n % 2 == 0);
datos.Add(4);
Console.WriteLine(string.Join(", ", pares));

// Salida esperada:
// 2, 4
