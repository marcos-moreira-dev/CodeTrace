// Las cadenas normales escapan comillas; las verbatim las duplican.
// Compilar: dotnet build
// Ejecutar: dotnet run

string normal = "Dijo \"hola\".";
string literal = @"Dijo ""hola"".";
Console.WriteLine(normal == literal);

// Salida esperada:
// True
