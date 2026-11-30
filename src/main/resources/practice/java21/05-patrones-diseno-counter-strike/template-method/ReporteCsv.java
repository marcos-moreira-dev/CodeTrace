// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainTemplateCS.java ProcesoReporte.java ReporteCsv.java ReporteTexto.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.template.MainTemplateCS
// Dominio: Counter-Strike — un resumen de resultados de Counter-Strike se imprime en texto o CSV.
// Patrón: Template Method; ejemplo didáctico independiente.
// Glosario: CT = equipo antiterrorista; CSV = datos separados por coma; mapa = escenario virtual.
package codetrace.practica.counterstrike.template;

/** Variante concreta: mismo flujo, formato de campos separados por coma. */
public final class ReporteCsv extends ProcesoReporte {
    // Construye la cabecera y el primer campo del registro simplificado.
    @Override protected String encabezado(String mapa) {
        return "mapa,rondasCt;" + mapa + ",";
    }
    // Completa el registro con la puntuación numérica.
    @Override protected String detalle(int rondasCt) {
        return Integer.toString(rondasCt);
    }
}

// Salida esperada:
//   Texto: Partida de_dust2: CT=7
//   CSV: mapa,rondasCt;de_dust2,7
