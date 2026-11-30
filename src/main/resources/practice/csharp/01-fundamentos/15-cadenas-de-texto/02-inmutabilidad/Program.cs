// Los métodos de string devuelven nuevas cadenas en lugar de modificar la original.
// Compilar: dotnet build
// Ejecutar: dotnet run

string texto = "pan";
string mayusculas = texto.ToUpperInvariant();
Console.WriteLine(texto);
Console.WriteLine(mayusculas);

// Salida esperada:
// pan
// PAN
