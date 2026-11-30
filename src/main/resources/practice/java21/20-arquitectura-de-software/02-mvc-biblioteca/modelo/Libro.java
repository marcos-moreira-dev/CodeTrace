// Tema:
// MVC de consola. La biblioteca presta y devuelve libros. El controlador interpreta acciones, el modelo conserva y valida el estado, la vista presenta los resultados; no se necesita interfaz gráfica.
// Rol: Entidad que encapsula disponibilidad.
// Modalidad: aplicación real de consola, datos ficticios en memoria.
// Compilar: javac --release 21 -encoding UTF-8 -d build modelo/Libro.java modelo/Biblioteca.java vista/VistaBiblioteca.java controlador/ControladorPrestamos.java Main.java
// Ejecutar: java -cp build Main (desde la raíz del microproyecto).

package modelo;

public class Libro {
    private final String titulo;
    private boolean prestado;
    // Inicializa un libro que comienza disponible.
    public Libro(String titulo) { this.titulo = titulo; }
    // Expone la identificación legible del libro para los consumidores del modelo.
    public String titulo() { return titulo; }
    // Consulta el estado de disponibilidad sin modificarlo.
    public boolean disponible() { return !prestado; }
    // Protege la transición a prestado e impide préstamos duplicados.
    public void prestar() {
        if (prestado) throw new IllegalStateException("Ocupado");
        prestado = true;
    }
    // Restaura la disponibilidad únicamente si existía un préstamo activo.
    public void devolver() {
        if (!prestado) throw new IllegalStateException("No prestado");
        prestado = false;
    }
}

// Salida esperada:
// El principito: prestado
// Operacion rechazada
// El principito: disponible
