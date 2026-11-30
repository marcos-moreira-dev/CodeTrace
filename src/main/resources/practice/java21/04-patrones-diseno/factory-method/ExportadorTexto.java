// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Reportes de un torneo competitivo ficticio.
// Patrón factory-method: Delegar la creación del tipo de exportador a un subtipo.
// Glosario: Reporte: resumen de resultados de rondas.
// Compilar: javac --release 21 -encoding UTF-8 -d . CreadorExportadores.java CreadorTexto.java Exportador.java ExportadorTexto.java MainFactoryMethod.java
// Ejecutar: java -cp . codetrace.factorymethod.MainFactoryMethod
package codetrace.factorymethod;
// Producto concreto que implementa el formato de texto.
public final class ExportadorTexto implements Exportador {
    // Materializa la salida textual solicitada por el creador.
    @Override public String exportar(String contenido) {
        return "TEXTO: " + contenido;
    }
}

// Salida esperada:
//   TEXTO: Factura 001
