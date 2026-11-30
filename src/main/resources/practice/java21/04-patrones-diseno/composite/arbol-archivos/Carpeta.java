// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Árbol de archivos de mapas y recursos del videojuego.
// Patrón composite: Tratar hojas y contenedores con una misma interfaz.
// Glosario: Mapa: escenario virtual; recurso: archivo usado por el juego.
// Este archivo define exactamente un tipo reutilizable, sin main.
// Compilar: javac --release 21 -encoding UTF-8 -d . Archivo.java Carpeta.java Elemento.java MainComposite.java
// Ejecutar: java -cp . codetrace.practica.patrones.composite.MainComposite

package codetrace.practica.patrones.composite;

/** Ejemplo de consola: ejecutar codetrace.practica.patrones.composite.MainComposite; salida esperada: Bytes: 220. */

import java.util.ArrayList;
import java.util.List;

/** Componente compuesto que suma recursivamente el tamaño de sus hijos. */
public final class Carpeta implements Elemento {
    private final String nombre;
    private final List<Elemento> hijos = new ArrayList<>();

    // Inicializa un contenedor vacío identificado por su nombre.
    public Carpeta(String nombre) { this.nombre = nombre; }

    // Incorpora una hoja u otro compuesto; solo impide ciclos directos, no todos los ciclos posibles.
    public void agregar(Elemento elemento) {
        if (elemento == this) throw new IllegalArgumentException("Ciclo directo");
        hijos.add(elemento);
    }

    // Delega el cálculo a cada hijo mediante el contrato común y combina sus tamaños.
    @Override public int bytes() {
        return hijos.stream().mapToInt(Elemento::bytes).sum();
    }

    // Identifica el contenedor sin intervenir en el cálculo de su peso.
    public String nombre() { return nombre; }
}

// Salida esperada:
//   Bytes: 220
