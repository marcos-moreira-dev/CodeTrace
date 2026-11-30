// Una propiedad con solo get puede inicializarse en el constructor de su clase.
// Compilar: dotnet build
// Ejecutar: dotnet run

Producto producto = new Producto("Pera");
Console.WriteLine(producto.Nombre);

class Producto
{
    public string Nombre { get; }

    public Producto(string nombre)
    {
        Nombre = nombre;
    }
}

// Salida esperada:
// Pera
