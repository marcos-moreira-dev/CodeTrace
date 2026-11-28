// Los constructores pueden aceptar distintos argumentos;
// this delega la inicialización a otro constructor.
// Compilar: dotnet build
// Ejecutar: dotnet run

Libro primero = new Libro("Atlas");
Libro segundo = new Libro("Mapa", 2020);
Console.WriteLine(primero.Anio?.ToString() ?? "Sin año");
Console.WriteLine(segundo.Anio);

class Libro
{
    public string Titulo;
    public int? Anio;

    public Libro(string titulo) : this(titulo, null) { }
    public Libro(string titulo, int? anio)
    {
        Titulo = titulo;
        Anio = anio;
    }
}

// Salida esperada:
// Sin año
// 2020
