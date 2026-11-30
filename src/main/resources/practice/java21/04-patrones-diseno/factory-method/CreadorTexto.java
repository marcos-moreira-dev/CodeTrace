// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Reportes de un torneo competitivo ficticio.
// Patrón factory-method: Delegar la creación del tipo de exportador a un subtipo.
// Glosario: Reporte: resumen de resultados de rondas.
// Compilar: javac --release 21 -encoding UTF-8 -d . CreadorExportadores.java CreadorTexto.java Exportador.java ExportadorTexto.java MainFactoryMethod.java
// Ejecutar: java -cp . codetrace.factorymethod.MainFactoryMethod
package codetrace.factorymethod;
// Creador concreto que selecciona el exportador de texto.
public final class CreadorTexto extends CreadorExportadores {
    // Implementa el punto de extensión del creador abstracto.
    @Override protected Exportador crear() {
        return new ExportadorTexto();
    }
}

// Salida esperada:
//   TEXTO: Factura 001
