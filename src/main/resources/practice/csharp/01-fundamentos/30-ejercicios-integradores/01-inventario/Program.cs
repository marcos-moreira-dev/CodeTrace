// Una clase reúne el estado del inventario y las reglas que protegen sus existencias.
// Compilar: dotnet build
// Ejecutar: dotnet run

var stock = new Inventario(5);
Console.WriteLine(stock.Vender(2));
Console.WriteLine(stock.Vender(4));
Console.WriteLine(stock.Cantidad);

class Inventario
{
    public int Cantidad { get; private set; }
    public Inventario(int cantidad) => Cantidad = cantidad;
    public bool Vender(int cantidad)
    {
        if (cantidad <= 0 || cantidad > Cantidad) return false;
        Cantidad -= cantidad;
        return true;
    }
}

// Salida esperada:
// True
// False
// 3
