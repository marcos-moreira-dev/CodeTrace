// Un accesor set puede validar el valor antes de guardarlo.
// Compilar: dotnet build
// Ejecutar: dotnet run

Producto producto = new Producto();
producto.Stock = 5;
producto.Stock = -2;
Console.WriteLine(producto.Stock);

class Producto
{
    private int stock;
    public int Stock
    {
        get => stock;
        set
        {
            if (value >= 0) stock = value;
        }
    }
}

// Salida esperada:
// 5
