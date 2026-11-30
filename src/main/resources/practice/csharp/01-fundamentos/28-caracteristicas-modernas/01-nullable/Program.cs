// int? representa un entero que también puede contener null.
// Compilar: dotnet build
// Ejecutar: dotnet run

int? cantidad = null;
Console.WriteLine(cantidad ?? 0);

// Salida esperada:
// 0
