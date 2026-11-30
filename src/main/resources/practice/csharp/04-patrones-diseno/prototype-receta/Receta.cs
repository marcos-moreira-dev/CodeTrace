// Clonar crea una colección independiente; una copia superficial compartiría la lista.
sealed class Receta(string nombre, IEnumerable<string> ingredientes)
{
    public string Nombre { get; } = nombre;
    public List<string> Ingredientes { get; } = [.. ingredientes];
    public Receta Clonar() => new(Nombre, Ingredientes);
}
