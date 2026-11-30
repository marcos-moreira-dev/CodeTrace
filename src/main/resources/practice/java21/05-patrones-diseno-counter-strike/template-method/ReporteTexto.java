// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainTemplateCS.java ProcesoReporte.java ReporteCsv.java ReporteTexto.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.template.MainTemplateCS
// Dominio: Counter-Strike — un resumen de resultados de Counter-Strike se imprime en texto o CSV.
// Patrón: Template Method; ejemplo didáctico independiente.
// Glosario: CT = equipo antiterrorista; CSV = datos separados por coma; mapa = escenario virtual.
package codetrace.practica.counterstrike.template;

/** Variante concreta: informa el mapa y el marcador como frase. */
public final class ReporteTexto extends ProcesoReporte {
    // Representa el escenario en una frase.
    @Override protected String encabezado(String mapa) {
        return "Partida " + mapa + ": ";
    }
    // Completa la frase con la puntuación del equipo.
    @Override protected String detalle(int rondasCt) {
        return "CT=" + rondasCt;
    }
}

// Salida esperada:
//   Texto: Partida de_dust2: CT=7
//   CSV: mapa,rondasCt;de_dust2,7
