// Un campo privado protege el estado; los métodos controlan sus modificaciones.
// Compilar: dotnet build
// Ejecutar: dotnet run

Cuenta cuenta = new Cuenta();
cuenta.Depositar(5);
Console.WriteLine(cuenta.Saldo);

class Cuenta
{
    private int saldo;
    public int Saldo => saldo;
    public void Depositar(int cantidad)
    {
        if (cantidad > 0) saldo += cantidad;
    }
}

// Salida esperada:
// 5
