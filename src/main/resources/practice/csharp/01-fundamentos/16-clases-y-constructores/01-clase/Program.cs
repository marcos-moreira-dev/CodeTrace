// Una clase define los miembros que tendrán sus instancias.
// Compilar: dotnet build
// Ejecutar: dotnet run

Producto producto = new Producto();
producto.Nombre = "Pan";
Console.WriteLine(producto.Nombre);

class Producto
{
    public string Nombre = "";
}

// Salida esperada:
// Pan
