// this distingue un miembro de instancia de un parámetro con el mismo nombre.
// Compilar: dotnet build
// Ejecutar: dotnet run

Producto producto = new Producto("Uva");
Console.WriteLine(producto.nombre);

class Producto
{
    public string nombre;

    public Producto(string nombre)
    {
        this.nombre = nombre;
    }
}

// Salida esperada:
// Uva
