// Una propiedad automática proporciona acceso get y set sin declarar el campo de respaldo.
// Compilar: dotnet build
// Ejecutar: dotnet run

Producto producto = new Producto();
producto.Nombre = "Pan";
Console.WriteLine(producto.Nombre);

class Producto
{
    public string Nombre { get; set; } = "";
}

// Salida esperada:
// Pan
