// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoRonda.java MainCadenaCS.java ManejadorAviso.java ManejadorInventario.java ManejadorReconocimiento.java ManejadorRescate.java TipoAviso.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.cadena.MainCadenaCS
// Dominio: Counter-Strike — avisos de una ronda enviados a responsables.
// Patrón: Chain of Responsibility. Cada componente tiene su propia responsabilidad.
// Glosario: Rehén = personaje virtual que se rescata; MP9 = nombre de subfusil en el inventario del videojuego; minimapa = vista pequeña del escenario.
package codetrace.practica.counterstrike.cadena;

/** Atiende solamente eventos que mencionan el objetivo de rescate. */
public final class ManejadorRescate extends ManejadorAviso {
    // Selecciona su categoría de evento y delega las solicitudes restantes.
    @Override public String atender(AvisoRonda aviso) {
        if (aviso.tipo() == TipoAviso.REHEN)
            return "Rescate: " + aviso.detalle();
        return delegar(aviso); // No corresponde: pasa al siguiente eslabón.
    }
}

// Salida esperada:
//   Rescate: rehén virtual liberado
//   Reconocimiento: rival marcado en el minimapa
//   Inventario: MP9 registrado como objeto virtual
//   Sin responsable: evento del servidor no reconocido
