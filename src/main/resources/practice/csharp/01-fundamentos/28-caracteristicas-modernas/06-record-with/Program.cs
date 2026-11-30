// with crea una copia de un record y cambia solo los miembros indicados.
// Compilar: dotnet build
// Ejecutar: dotnet run

var original = new Producto("Pan", 3);
var copia = original with { Cantidad = 5 };

Console.WriteLine(original.Cantidad);
Console.WriteLine(copia.Cantidad);

record Producto(string Nombre, int Cantidad);

// Salida esperada:
// 3
// 5
