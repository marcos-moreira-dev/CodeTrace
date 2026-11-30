// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ArchivoMapa.java CarpetaMapa.java MainCompositeCS.java RecursoMapa.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.composite.MainCompositeCS
// Dominio: Counter-Strike — árbol de mapas y archivos del juego, sin cargar contenidos protegidos.
// Patrón: Composite; ejercicio educativo no oficial.
// Glosario: Mapa = escenario virtual; recurso = archivo del videojuego; carpeta = contenedor de recursos.
package codetrace.practica.counterstrike.composite;

/** Elemento común: tanto archivos como carpetas responden a contar(). */
public sealed interface RecursoMapa permits ArchivoMapa, CarpetaMapa {
    // Operación polimórfica que permite contar cualquier subárbol.
    int contar();
}

// Salida esperada:
//   Mapas registrados: 3
