// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainTemplateCS.java ProcesoReporte.java ReporteCsv.java ReporteTexto.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.template.MainTemplateCS
// Dominio: Counter-Strike — un resumen de resultados de Counter-Strike se imprime en texto o CSV.
// Patrón: Template Method; ejemplo didáctico independiente.
// Glosario: CT = equipo antiterrorista; CSV = datos separados por coma; mapa = escenario virtual.
package codetrace.practica.counterstrike.template;

/** Template Method: define la SECUENCIA invariable del reporte. */
public abstract class ProcesoReporte {
    // Fija la secuencia de generación que todas las variantes deben respetar.
    public final String generar(String mapa, int rondasCt) {
        // Método final: todas las variantes siguen estas dos etapas.
        String inicio = encabezado(mapa);
        String datos = detalle(rondasCt);
        return inicio + datos;
    }

    // Punto de extensión que determina cómo representar la identificación del escenario.
    protected abstract String encabezado(String mapa);
    // Punto de extensión que determina cómo representar el resultado.
    protected abstract String detalle(int rondasCt);
}

// Salida esperada:
//   Texto: Partida de_dust2: CT=7
//   CSV: mapa,rondasCt;de_dust2,7
