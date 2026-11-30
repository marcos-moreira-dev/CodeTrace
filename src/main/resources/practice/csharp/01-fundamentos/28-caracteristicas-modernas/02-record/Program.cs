// Un record proporciona igualdad por valor para sus miembros de datos.
// Compilar: dotnet build
// Ejecutar: dotnet run

var a = new Punto(2, 3);
var b = new Punto(2, 3);
Console.WriteLine(a == b);

record Punto(int X, int Y);

// Salida esperada:
// True
