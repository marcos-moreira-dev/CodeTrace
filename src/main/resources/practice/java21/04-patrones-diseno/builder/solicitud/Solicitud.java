// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Consulta de estadísticas de un torneo ficticio.
// Patrón builder: Construir solicitudes gradualmente con datos opcionales.
// Glosario: Estadística: resultado agregado de partidas; torneo: competición por equipos.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainBuilder.java Solicitud.java
// Ejecutar: java -cp . codetrace.practica.patrones.builder.MainBuilder

package codetrace.practica.patrones.builder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Producto inmutable construido en varios pasos con un Builder.
 * Los campos se copian para que el resultado no cambie si se
 * reutiliza el constructor. El Builder valida antes de construir.
 */
public record Solicitud(String ruta,String metodo,List<String> cabeceras) {
    // Protege los datos obligatorios y crea una copia inmutable de las cabeceras.
    public Solicitud {
        Objects.requireNonNull(ruta);Objects.requireNonNull(metodo);
        cabeceras=List.copyOf(cabeceras);
    }
    // Acumula opciones de construcción sin exponer un producto parcialmente configurado.
    public static final class Builder {
        private String ruta,metodo="GET";
        private final List<String> cabeceras=new ArrayList<>();
        // Configura el destino y permite encadenar otra opción.
        public Builder ruta(String ruta){this.ruta=ruta;return this;}
        // Reemplaza el método predeterminado de la solicitud.
        public Builder metodo(String metodo){this.metodo=metodo;return this;}
        // Agrega una cabecera opcional al estado de construcción.
        public Builder cabecera(String valor){cabeceras.add(valor);return this;}
        // Valida las opciones acumuladas y materializa un producto independiente del constructor.
        public Solicitud construir(){
            if(ruta==null||!ruta.startsWith("/")||metodo==null||metodo.isBlank())
                throw new IllegalStateException("Solicitud inválida");
            return new Solicitud(ruta,metodo,cabeceras);
        }
    }
}

// Salida esperada:
//   POST /facturas (1 cabecera)
