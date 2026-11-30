// El dominio protege el stock contra ventas inválidas.

public class Producto(string nombre, int stock) {
    public string Nombre { get; } = nombre;
    public int Stock { get; private set; } = stock;
    public void Vender(int cantidad) {
        if (cantidad <= 0 || cantidad > Stock) throw new ArgumentException("Cantidad invalida");
        Stock -= cantidad;
    }
}
