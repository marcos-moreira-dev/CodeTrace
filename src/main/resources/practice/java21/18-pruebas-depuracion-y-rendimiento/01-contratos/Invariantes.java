// Tema:
// Un invariante debe mantenerse después de cada operación pública. El inventario nunca puede quedar negativo ni superar su capacidad; los cambios inválidos no alteran el estado.
// Modalidad: ejecución real con JDK 21.
// Compilar: javac --release 21 -encoding UTF-8 Invariantes.java
// Ejecutar: java Invariantes

public class Invariantes {
    private final int capacidad;
    private int cantidad;
    // Establece la capacidad y parte de un inventario vacío que satisface la invariante.
    public Invariantes(int capacidad) {
        if (capacidad < 0) throw new IllegalArgumentException("Capacidad");
        this.capacidad = capacidad;
    }
    // Valida la capacidad restante antes de modificar el inventario.
    public void agregar(int n) {
        if (n < 0 || n > capacidad - cantidad) throw new IllegalArgumentException("Cantidad");
        cantidad += n;
        comprobar();
    }
    // Impide que una retirada válida deje existencias negativas.
    public void retirar(int n) {
        if (n < 0 || n > cantidad) throw new IllegalArgumentException("Cantidad");
        cantidad -= n;
        comprobar();
    }
    // Verifica la condición que debe mantenerse después de cada operación pública.
    private void comprobar() {
        if (cantidad < 0 || cantidad > capacidad) throw new AssertionError("Invariante");
    }

    // Comprueba operaciones válidas y que una solicitud inválida no altera el estado.
    public static void main(String[] args) throws Exception {
        Invariantes stock = new Invariantes(10);
        stock.agregar(7);
        stock.retirar(2);
        try { stock.retirar(6); }
        catch (IllegalArgumentException e) { System.out.println("Retiro rechazado"); }
        System.out.println("Stock: " + stock.cantidad);
    }
}

// Salida esperada:
// Retiro rechazado
// Stock: 5
