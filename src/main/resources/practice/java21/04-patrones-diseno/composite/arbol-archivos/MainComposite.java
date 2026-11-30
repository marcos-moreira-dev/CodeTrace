// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Árbol de archivos de mapas y recursos del videojuego.
// Patrón composite: Tratar hojas y contenedores con una misma interfaz.
// Glosario: Mapa: escenario virtual; recurso: archivo usado por el juego.
// Compilar: javac --release 21 -encoding UTF-8 -d . Archivo.java Carpeta.java Elemento.java MainComposite.java
// Ejecutar: java -cp . codetrace.practica.patrones.composite.MainComposite

package codetrace.practica.patrones.composite;

/**
 * Cliente Composite: archivos y carpetas son Elemento.
 *
 * <p>El cliente calcula el tamaño total sin condicionales por tipo,
 * porque hojas y compuestos exponen el mismo contrato. Una carpeta
 * puede contener otra carpeta; es un árbol, NO un grafo cíclico.
 * Es responsabilidad del dominio impedir introducir ancestros,
 * omitida aquí salvo el caso directo para mantener el ejemplo breve.
 */
public final class MainComposite {
    // Construye un árbol de recursos ficticios y comprueba la suma recursiva desde la raíz.
    public static void main(String[] args) {
        var raiz=new Carpeta("proyecto");
        var fuentes=new Carpeta("src");
        fuentes.agregar(new Archivo("Main.java",120));
        fuentes.agregar(new Archivo("App.java",80));
        raiz.agregar(fuentes);raiz.agregar(new Archivo("README.md",20));
        if(raiz.bytes()!=220)throw new AssertionError("Composite");
        System.out.println("Bytes: "+raiz.bytes());
    }
}

/*
 * Salida esperada de consola:
 *   Bytes: 220
 * La suma recursiva incluye Main.java (120), App.java (80) y README.md (20).
 */

