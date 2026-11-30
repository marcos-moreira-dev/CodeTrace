// catch maneja entradas inválidas; finally se ejecuta
// tanto si hay excepción como si no.
// Compilar: dotnet build
// Ejecutar: dotnet run

// Entrada de ejemplo:
// -4

try
{
    int numero = int.Parse(Console.ReadLine()!);
    if (numero <= 0)
        throw new ArgumentOutOfRangeException(nameof(numero));
    Console.WriteLine(Math.Sqrt(numero));
}
catch (FormatException)
{
    Console.WriteLine("Dato inválido");
}
catch (OverflowException)
{
    Console.WriteLine("Dato inválido");
}
catch (ArgumentOutOfRangeException)
{
    Console.WriteLine("Dato inválido");
}
finally
{
    Console.WriteLine("Fin");
}

// Salida esperada:
// Dato inválido
// Fin
