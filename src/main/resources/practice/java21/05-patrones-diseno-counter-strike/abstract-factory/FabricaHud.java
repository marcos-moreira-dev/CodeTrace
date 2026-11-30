// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . EtiquetaInventario.java EtiquetaMarcador.java FabricaHud.java FabricaHudClara.java FabricaHudOscura.java InventarioClaro.java InventarioOscuro.java MainAbstractFactoryCS.java MarcadorClaro.java MarcadorOscuro.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.abstractfactory.MainAbstractFactoryCS
// Dominio: Counter-Strike — un HUD permite presentar el marcador y el inventario con temas claro u oscuro.
// Patrón: Abstract Factory; ejercicio independiente, no oficial.
// Glosario: HUD = indicadores superpuestos a la pantalla; inventario = lista de objetos virtuales; MP9 = subfusil representado como elemento del juego.
package codetrace.practica.counterstrike.abstractfactory;

/** Una sola fábrica crea DOS tipos de producto de la misma familia visual. */
public interface FabricaHud {
    // Crea el marcador de la familia visual seleccionada.
    EtiquetaMarcador crearMarcador();
    // Crea un inventario compatible con ese marcador.
    EtiquetaInventario crearInventario();
}

// Salida esperada:
//   Claro: [CLARO] CT=5 | [CLARO] equipo=MP9
//   Oscuro: [OSCURO] CT=5 | [OSCURO] equipo=MP9
