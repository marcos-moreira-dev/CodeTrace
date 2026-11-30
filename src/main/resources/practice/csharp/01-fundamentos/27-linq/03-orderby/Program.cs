// OrderBy ordena los elementos según la clave seleccionada.
// Compilar: dotnet build
// Ejecutar: dotnet run

string[] frutas = { "Uva", "Pera", "Mango" };
var ordenadas = frutas.OrderBy(s => s.Length);
Console.WriteLine(string.Join(", ", ordenadas));

// Salida esperada:
// Uva, Pera, Mango
