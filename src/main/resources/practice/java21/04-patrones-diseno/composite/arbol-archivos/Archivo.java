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

/** Hoja inmutable; su peso se obtiene del componente del record. */
public record Archivo(String nombre, int bytes) implements Elemento {
    // Protege la invariante de tamaño no negativo de una hoja.
    public Archivo {
        if (bytes < 0) throw new IllegalArgumentException("bytes");
    }
}

// Salida esperada:
//   Bytes: 220
