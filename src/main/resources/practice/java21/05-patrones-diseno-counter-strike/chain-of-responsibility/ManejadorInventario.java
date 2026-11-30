// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoRonda.java MainCadenaCS.java ManejadorAviso.java ManejadorInventario.java ManejadorReconocimiento.java ManejadorRescate.java TipoAviso.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.cadena.MainCadenaCS
// Dominio: Counter-Strike — avisos de una ronda enviados a responsables.
// Patrón: Chain of Responsibility. Cada componente tiene su propia responsabilidad.
// Glosario: Rehén = personaje virtual que se rescata; MP9 = nombre de subfusil en el inventario del videojuego; minimapa = vista pequeña del escenario.
package codetrace.practica.counterstrike.cadena;

/** Atiende cambios del inventario virtual, no de armas reales. */
public final class ManejadorInventario extends ManejadorAviso {
    // Resuelve solo su categoría y deja las demás a la cadena.
    @Override public String atender(AvisoRonda aviso) {
        if (aviso.tipo() == TipoAviso.EQUIPAMIENTO)
            return "Inventario: " + aviso.detalle();
        return delegar(aviso);
    }
}

// Salida esperada:
//   Rescate: rehén virtual liberado
//   Reconocimiento: rival marcado en el minimapa
//   Inventario: MP9 registrado como objeto virtual
//   Sin responsable: evento del servidor no reconocido
