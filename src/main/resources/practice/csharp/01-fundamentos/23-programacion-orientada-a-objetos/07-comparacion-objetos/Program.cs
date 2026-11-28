// IComparable<T> establece el orden natural de un tipo; Sort utiliza CompareTo.
// Compilar: dotnet build
// Ejecutar: dotnet run

var libros = new List<Libro> { new("Sol", 210), new("Mar", 90), new("Rio", 150) };
libros.Sort();
foreach (Libro libro in libros) Console.WriteLine(libro.Titulo);

record Libro(string Titulo, int Paginas) : IComparable<Libro>
{
    public int CompareTo(Libro? otro) => otro is null ? 1 : Paginas.CompareTo(otro.Paginas);
}

// Salida esperada:
// Mar
// Rio
// Sol
