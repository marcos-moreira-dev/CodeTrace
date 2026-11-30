// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . CreadorCsv.java CreadorReporte.java CreadorTexto.java ExportadorCsv.java ExportadorResultado.java ExportadorTexto.java MainFactoryMethodCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.factorymethod.MainFactoryMethodCS
// Dominio: Counter-Strike — publicar resultados de rondas en texto o CSV.
// Patrón: Factory Method; ejercicio educativo no oficial.
// Glosario: CSV = datos separados por comas; reporte = resumen del marcador CT/T del juego.
package codetrace.practica.counterstrike.factorymethod;

/** Producto concreto: campos separados por coma, sin archivos externos. */
public final class ExportadorCsv implements ExportadorResultado {
    // Transforma la puntuación en la representación tabular simplificada del ejemplo.
    @Override public String exportar(int rondasCt) {
        return "equipo,rondas;CT," + rondasCt;
    }
}

// Salida esperada:
//   Texto: CT=7
//   CSV: equipo,rondas;CT,7
