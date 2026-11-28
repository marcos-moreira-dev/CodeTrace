// TryParse indica si la conversión fue válida sin lanzar una excepción por formato.
// Compilar: dotnet build
// Ejecutar: dotnet run

bool valido = int.TryParse("42", out int numero);
Console.WriteLine(valido);
Console.WriteLine(numero);

// Salida esperada:
// True
// 42
