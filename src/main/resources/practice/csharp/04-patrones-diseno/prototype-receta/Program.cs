// dotnet build
// dotnet run

var original = new Receta("Ensalada", ["Tomate"]);
var copia = original.Clonar();
copia.Ingredientes.Add("Lechuga");
Console.WriteLine(string.Join(", ", original.Ingredientes));
Console.WriteLine(string.Join(", ", copia.Ingredientes));

// Salida esperada:
// Tomate
// Tomate, Lechuga
