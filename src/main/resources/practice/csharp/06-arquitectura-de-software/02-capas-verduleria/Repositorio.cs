// La persistencia se implementa con un diccionario local.

public class Repositorio {
    private readonly Dictionary<string, Producto> datos = [];
    public void Guardar(Producto p) => datos[p.Nombre] = p;
    public Producto Buscar(string nombre) => datos[nombre];
}
