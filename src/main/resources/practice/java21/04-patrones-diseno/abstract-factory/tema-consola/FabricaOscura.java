// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Interfaz del torneo, con paneles claros y oscuros.
// Patrón abstract-factory: Crear familias de componentes compatibles sin conocer sus clases concretas.
// Glosario: HUD: indicadores gráficos de la partida mostrados en pantalla.
// Un archivo por contrato o implementación del patrón Abstract Factory.
// Compilar: javac --release 21 -encoding UTF-8 -d . Boton.java Dialogo.java Fabrica.java FabricaClara.java FabricaOscura.java MainAbstractFactory.java
// Ejecutar: java -cp . codetrace.practica.patrones.abstractfactory.MainAbstractFactory
// Salida esperada: [ OK ] / Ventana clara; < OK > / Ventana oscura.
package codetrace.practica.patrones.abstractfactory;

/** Familia concreta coherente para tema oscuro. */
public final class FabricaOscura implements Fabrica {
    // Proporciona el producto botón de la familia oscura.
    @Override public Boton boton() { return () -> "< OK >"; }
    // Proporciona el diálogo correspondiente al tema oscuro.
    @Override public Dialogo dialogo() { return () -> "Ventana oscura"; }
}

