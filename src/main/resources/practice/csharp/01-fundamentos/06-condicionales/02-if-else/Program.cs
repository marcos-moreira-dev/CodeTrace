// else define el camino alternativo cuando la condición es falsa.
// Compilar: dotnet build
// Ejecutar: dotnet run

int saldo = 5;
if (saldo >= 10)
{
    Console.WriteLine("Comprar");
}
else
{
    Console.WriteLine("Saldo insuficiente");
}

// Salida esperada:
// Saldo insuficiente
