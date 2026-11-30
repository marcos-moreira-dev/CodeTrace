// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ArchivoMapa.java CarpetaMapa.java MainCompositeCS.java RecursoMapa.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.composite.MainCompositeCS
// Dominio: Counter-Strike — árbol de mapas y archivos del juego, sin cargar contenidos protegidos.
// Patrón: Composite; ejercicio educativo no oficial.
// Glosario: Mapa = escenario virtual; recurso = archivo del videojuego; carpeta = contenedor de recursos.
package codetrace.practica.counterstrike.composite;

import java.util.ArrayList;
import java.util.List;

/** Compuesto: contiene recursos que pueden ser hojas u otras carpetas. */
public final class CarpetaMapa implements RecursoMapa {
    private final String nombre;
    private final List<RecursoMapa> hijos = new ArrayList<>();
    // Inicializa un compuesto vacío identificado por su nombre.
    public CarpetaMapa(String nombre) { this.nombre = nombre; }
    // Acepta cualquier recurso del contrato común; solo verifica ciclos directos.
    public void agregar(RecursoMapa recurso) {
        if (recurso == this) throw new IllegalArgumentException("Ciclo directo");
        hijos.add(recurso);
    }
    // Agrega las contribuciones de los hijos sin distinguir hojas de compuestos.
    @Override public int contar() {
        int cantidad = 0;
        // El mismo método contar() funciona para un archivo y para una carpeta.
        for (RecursoMapa hijo : hijos) cantidad += hijo.contar();
        return cantidad;
    }
    // Expone la identidad del contenedor, independiente del recuento.
    public String nombre() { return nombre; }
}

// Salida esperada:
//   Mapas registrados: 3
