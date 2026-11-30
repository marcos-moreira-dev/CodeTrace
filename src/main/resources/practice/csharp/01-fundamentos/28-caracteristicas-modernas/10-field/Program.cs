// field accede al campo de respaldo generado por el compilador y permite validar el valor en set.
// Compilar: dotnet build
// Ejecutar: dotnet run

var cuenta = new Cuenta();
cuenta.Saldo = 25;
Console.WriteLine(cuenta.Saldo);

try
{
    cuenta.Saldo = -1;
}
catch (ArgumentOutOfRangeException)
{
    Console.WriteLine(cuenta.Saldo);
}

class Cuenta
{
    public int Saldo
    {
        get;
        set => field = value >= 0
            ? value
            : throw new ArgumentOutOfRangeException(nameof(value));
    }
}

// Salida esperada:
// 25
// 25
