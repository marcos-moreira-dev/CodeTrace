// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . EtiquetaInventario.java EtiquetaMarcador.java FabricaHud.java FabricaHudClara.java FabricaHudOscura.java InventarioClaro.java InventarioOscuro.java MainAbstractFactoryCS.java MarcadorClaro.java MarcadorOscuro.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.abstractfactory.MainAbstractFactoryCS
// Dominio: Counter-Strike — un HUD permite presentar el marcador y el inventario con temas claro u oscuro.
// Patrón: Abstract Factory; ejercicio independiente, no oficial.
// Glosario: HUD = indicadores superpuestos a la pantalla; inventario = lista de objetos virtuales; MP9 = subfusil representado como elemento del juego.
package codetrace.practica.counterstrike.abstractfactory;

/** Producto oscuro que muestra objetos virtuales en el HUD. */
public final class InventarioOscuro implements EtiquetaInventario {
    // Representa el objeto virtual según la convención del tema oscuro.
    @Override public String dibujar(String item) { return "[OSCURO] equipo=" + item; }
}

// Salida esperada:
//   Claro: [CLARO] CT=5 | [CLARO] equipo=MP9
//   Oscuro: [OSCURO] CT=5 | [OSCURO] equipo=MP9
