// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ArchivoMapa.java CarpetaMapa.java MainCompositeCS.java RecursoMapa.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.composite.MainCompositeCS
// Dominio: Counter-Strike — árbol de mapas y archivos del juego, sin cargar contenidos protegidos.
// Patrón: Composite; ejercicio educativo no oficial.
// Glosario: Mapa = escenario virtual; recurso = archivo del videojuego; carpeta = contenedor de recursos.
package codetrace.practica.counterstrike.composite;

/** Cliente: no necesita preguntar si cada recurso es archivo o carpeta. */
public final class MainCompositeCS {
    // Construye un árbol de recursos y consulta el total mediante su raíz.
    public static void main(String[] args) {
        CarpetaMapa mapas = new CarpetaMapa("maps");
        CarpetaMapa oficiales = new CarpetaMapa("oficiales");

        // Estos nombres son ejemplos, no se copian archivos reales del juego.
        oficiales.agregar(new ArchivoMapa("de_dust2"));
        oficiales.agregar(new ArchivoMapa("de_inferno"));
        mapas.agregar(oficiales);
        mapas.agregar(new ArchivoMapa("cs_office"));

        // El contador recorre recursivamente los hijos del árbol.
        System.out.println("Mapas registrados: " + mapas.contar());
    }
}

// Salida esperada:
//   Mapas registrados: 3
