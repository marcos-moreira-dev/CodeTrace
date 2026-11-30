// Tema:
// MVVM. La heladería publica cambios de estado mediante PropertyChangeSupport. La vista observa el estado del ViewModel y envía acciones; el ViewModel no conoce la vista. No se requiere JavaFX.
// Rol: Mantiene estado de presentación observable; publica cambios y errores mediante propiedades.
// Modalidad: aplicación real de consola, datos ficticios en memoria.
// Compilar: javac --release 21 -encoding UTF-8 -d build modelo/Helado.java viewmodel/HeladoViewModel.java vista/VistaHeladeria.java Main.java
// Ejecutar: java -cp build Main (desde la raíz del microproyecto).

package viewmodel;

import modelo.Helado;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class HeladoViewModel {
    private final PropertyChangeSupport cambios = new PropertyChangeSupport(this);
    private String estado = "";
    // Registra un consumidor del estado de presentación sin acoplarse a una vista concreta.
    public void observar(PropertyChangeListener escucha) { cambios.addPropertyChangeListener("estado", escucha); }
    // Expone el último estado preparado para la interfaz.
    public String estado() { return estado; }
    // Interpreta la selección, consulta el modelo y transforma el resultado en estado observable.
    public void elegir(String sabor, int cantidad) {
        String nuevo;
        try {
            Helado helado = new Helado(sabor, cantidad);
            nuevo = helado.sabor() + ": " + helado.totalCentavos() + " centavos";
        } catch (IllegalArgumentException e) { nuevo = "Seleccion rechazada"; }
        String anterior = estado;
        estado = nuevo;
        // Notifica el cambio de propiedad; la vista decide cómo representarlo.
        cambios.firePropertyChange("estado", anterior, nuevo);
    }
}

// Salida esperada:
// vainilla: 200 centavos
// chocolate: 450 centavos
// Seleccion rechazada
