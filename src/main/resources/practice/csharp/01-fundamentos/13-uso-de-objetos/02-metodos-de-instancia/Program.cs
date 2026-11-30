// Un método de instancia opera sobre el valor del objeto que lo recibe.
// Compilar: dotnet build
// Ejecutar: dotnet run

var fecha = new DateTime(2026, 1, 15);
var siguiente = fecha.AddDays(3);
Console.WriteLine(siguiente.Day);

// Salida esperada:
// 18
