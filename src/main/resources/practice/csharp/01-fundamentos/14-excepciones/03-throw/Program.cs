// throw señala una condición excepcional de forma explícita.
// Compilar: dotnet build
// Ejecutar: dotnet run

static void Retirar(int n)
{
    if (n < 0) throw new ArgumentException("Cantidad negativa");
}

try
{
    Retirar(-2);
}
catch (ArgumentException error)
{
    Console.WriteLine(error.Message);
}

// Salida esperada:
// Cantidad negativa
