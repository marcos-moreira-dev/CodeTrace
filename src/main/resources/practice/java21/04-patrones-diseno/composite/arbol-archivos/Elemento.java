// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Árbol de archivos de mapas y recursos del videojuego.
// Patrón composite: Tratar hojas y contenedores con una misma interfaz.
// Glosario: Mapa: escenario virtual; recurso: archivo usado por el juego.
// Compilar: javac --release 21 -encoding UTF-8 -d . Archivo.java Carpeta.java Elemento.java MainComposite.java
// Ejecutar: java -cp . codetrace.practica.patrones.composite.MainComposite

package codetrace.practica.patrones.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite representa uniformemente hojas y grupos de objetos.
 * La carpeta agrega archivos/carpetas; el archivo es una hoja.
 * Cada tamaño se calcula de forma recursiva O(n), n nodos.
 * No son archivos reales del disco: modelo puro de consola.
 */
/** Contrato común de hojas y contenedores: Composite. */
public sealed interface Elemento permits Archivo, Carpeta {
    // Operación común que permite consultar hojas y compuestos sin distinguir sus clases.
    int bytes();
}

// Salida esperada:
//   Bytes: 220
