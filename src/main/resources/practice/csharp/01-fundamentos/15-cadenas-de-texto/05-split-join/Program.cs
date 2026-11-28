// Split separa una cadena y Join reúne elementos con un separador.
// Compilar: dotnet build
// Ejecutar: dotnet run

string[] partes = "pan,leche".Split(',');
Console.WriteLine(string.Join(" + ", partes));

// Salida esperada:
// pan + leche
