// El operador ?: selecciona uno de dos valores mediante una condición.
// Compilar: dotnet build
// Ejecutar: dotnet run

int edad = 16;
string categoria = edad >= 18 ? "Adulto" : "Menor";
Console.WriteLine(categoria);

// Salida esperada:
// Menor
