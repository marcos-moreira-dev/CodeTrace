// El constructor inicializa un objeto cuando se crea con new.
// Compilar: dotnet build
// Ejecutar: dotnet run

Producto producto = new Producto("Pera");
Console.WriteLine(producto.Nombre);

class Producto
{
    public string Nombre;

    public Producto(string nombre)
    {
        Nombre = nombre;
    }
}

// Salida esperada:
// Pera
