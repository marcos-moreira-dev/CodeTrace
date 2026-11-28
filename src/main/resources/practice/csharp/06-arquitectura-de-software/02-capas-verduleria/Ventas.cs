// El servicio coordina dominio y repositorio, sin imprimir en consola.

public class Ventas(Repositorio repo) {
    public int Vender(string nombre, int cantidad) {
        Producto p = repo.Buscar(nombre);
        p.Vender(cantidad);
        repo.Guardar(p);
        return p.Stock;
    }
}
