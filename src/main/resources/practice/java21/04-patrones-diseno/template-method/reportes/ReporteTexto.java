// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Informe del torneo que se publica con formatos diferentes.
// Patrón template-method: Fijar el proceso común y personalizar sus pasos concretos.
// Glosario: Reporte: resumen de datos de las rondas, no instrucciones tácticas.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainTemplateMethod.java ProcesoReporte.java ReporteCsv.java ReporteTexto.java
// Ejecutar: java -cp . codetrace.practica.patrones.templatemethod.MainTemplateMethod
// Salida esperada: == ventas == / Total: 15 / titulo,total / ventas,15
package codetrace.practica.patrones.templatemethod;

/** Variante concreta: personaliza las fases del reporte de texto. */
public final class ReporteTexto extends ProcesoReporte {
    // Personaliza el encabezado de la variante de texto.
    @Override protected String encabezado(String titulo) {
        return "== " + titulo + " ==\n";
    }
    // Presenta el total con una etiqueta legible, sin alterar el algoritmo global.
    @Override protected String detalle(int total) {
        return "Total: " + total;
    }
}

