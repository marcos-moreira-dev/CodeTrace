// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoRonda.java MainCadenaCS.java ManejadorAviso.java ManejadorInventario.java ManejadorReconocimiento.java ManejadorRescate.java TipoAviso.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.cadena.MainCadenaCS
// Dominio: Counter-Strike — avisos de una ronda enviados a responsables.
// Patrón: Chain of Responsibility. Cada componente tiene su propia responsabilidad.
// Glosario: Rehén = personaje virtual que se rescata; MP9 = nombre de subfusil en el inventario del videojuego; minimapa = vista pequeña del escenario.
package codetrace.practica.counterstrike.cadena;

import java.util.Objects;

/** Handler abstracto. Si no resuelve un aviso, lo entrega al siguiente. */
public abstract class ManejadorAviso {
    private ManejadorAviso siguiente;

    // Configura el sucesor mediante el contrato abstracto del manejador.
    public final ManejadorAviso enlazar(ManejadorAviso nuevo) {
        // Retornamos el nuevo eslabón para poder escribir a.enlazar(b).enlazar(c).
        siguiente = Objects.requireNonNull(nuevo);
        return nuevo;
    }

    // Define la operación común: resolver la solicitud o delegarla.
    public abstract String atender(AvisoRonda aviso);

    // Envía la solicitud al sucesor sin que el cliente tenga que conocerlo.
    protected final String delegar(AvisoRonda aviso) {
        // No inventamos un responsable: la cadena puede terminar sin respuesta.
        return siguiente == null
                ? "Sin responsable: " + aviso.detalle()
                : siguiente.atender(aviso);
    }
}

// Salida esperada:
//   Rescate: rehén virtual liberado
//   Reconocimiento: rival marcado en el minimapa
//   Inventario: MP9 registrado como objeto virtual
//   Sin responsable: evento del servidor no reconocido
