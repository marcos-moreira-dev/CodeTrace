// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . CreadorCsv.java CreadorReporte.java CreadorTexto.java ExportadorCsv.java ExportadorResultado.java ExportadorTexto.java MainFactoryMethodCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.factorymethod.MainFactoryMethodCS
// Dominio: Counter-Strike — publicar resultados de rondas en texto o CSV.
// Patrón: Factory Method; ejercicio educativo no oficial.
// Glosario: CSV = datos separados por comas; reporte = resumen del marcador CT/T del juego.
package codetrace.practica.counterstrike.factorymethod;

/** Producto concreto: salida legible para el espectador. */
public final class ExportadorTexto implements ExportadorResultado {
    // Transforma el dato a la representación textual del producto concreto.
    @Override public String exportar(int rondasCt) {
        return "CT=" + rondasCt;
    }
}

// Salida esperada:
//   Texto: CT=7
//   CSV: equipo,rondas;CT,7
