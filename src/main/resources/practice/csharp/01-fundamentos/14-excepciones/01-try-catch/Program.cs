// catch maneja una excepción del tipo declarado y permite continuar.
// Compilar: dotnet build
// Ejecutar: dotnet run

try
{
    int.Parse("abc");
}
catch (FormatException)
{
    Console.WriteLine("Número inválido");
}

// Salida esperada:
// Número inválido
