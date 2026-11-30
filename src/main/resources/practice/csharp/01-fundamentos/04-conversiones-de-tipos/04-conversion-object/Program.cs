// Una referencia object que contiene una cadena puede convertirse a string.
// Compilar: dotnet build
// Ejecutar: dotnet run

object dato = "Teclado";
string nombre = (string)dato;
Console.WriteLine(nombre);

// Salida esperada:
// Teclado
