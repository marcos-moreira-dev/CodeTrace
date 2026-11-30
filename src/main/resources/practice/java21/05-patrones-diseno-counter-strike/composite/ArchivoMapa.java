// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ArchivoMapa.java CarpetaMapa.java MainCompositeCS.java RecursoMapa.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.composite.MainCompositeCS
// Dominio: Counter-Strike — árbol de mapas y archivos del juego, sin cargar contenidos protegidos.
// Patrón: Composite; ejercicio educativo no oficial.
// Glosario: Mapa = escenario virtual; recurso = archivo del videojuego; carpeta = contenedor de recursos.
package codetrace.practica.counterstrike.composite;

/** Hoja del árbol: un archivo representa un único recurso de mapa. */
public record ArchivoMapa(String nombre) implements RecursoMapa {
    // Una hoja contribuye exactamente una unidad al total.
    @Override public int contar() { return 1; }
}

// Salida esperada:
//   Mapas registrados: 3
