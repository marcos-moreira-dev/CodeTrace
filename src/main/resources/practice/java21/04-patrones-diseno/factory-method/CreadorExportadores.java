// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Reportes de un torneo competitivo ficticio.
// Patrón factory-method: Delegar la creación del tipo de exportador a un subtipo.
// Glosario: Reporte: resumen de resultados de rondas.
// Compilar: javac --release 21 -encoding UTF-8 -d . CreadorExportadores.java CreadorTexto.java Exportador.java ExportadorTexto.java MainFactoryMethod.java
// Ejecutar: java -cp . codetrace.factorymethod.MainFactoryMethod
package codetrace.factorymethod;
// Creador abstracto que define el flujo común y deja la elección del producto a sus subclases.
public abstract class CreadorExportadores {
    // Método fábrica que permite a una subclase seleccionar el producto concreto.
    protected abstract Exportador crear();
    // Utiliza el producto creado sin conocer su implementación concreta.
    public final String preparar(String contenido) {
        return crear().exportar(contenido);
    }
}

// Salida esperada:
//   TEXTO: Factura 001
