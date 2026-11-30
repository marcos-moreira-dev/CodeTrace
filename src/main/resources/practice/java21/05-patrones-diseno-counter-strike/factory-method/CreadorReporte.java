// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . CreadorCsv.java CreadorReporte.java CreadorTexto.java ExportadorCsv.java ExportadorResultado.java ExportadorTexto.java MainFactoryMethodCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.factorymethod.MainFactoryMethodCS
// Dominio: Counter-Strike — publicar resultados de rondas en texto o CSV.
// Patrón: Factory Method; ejercicio educativo no oficial.
// Glosario: CSV = datos separados por comas; reporte = resumen del marcador CT/T del juego.
package codetrace.practica.counterstrike.factorymethod;

/** Creator: define el flujo común y delega la creación a una subclase. */
public abstract class CreadorReporte {
    // Punto de extensión que deja la elección del producto a los creadores concretos.
    protected abstract ExportadorResultado crearExportador();

    // Define el procedimiento común usando únicamente el contrato del producto creado.
    public final String publicar(int rondasCt) {
        // Este algoritmo no cambia cuando se agrega otro tipo de exportador.
        ExportadorResultado exportador = crearExportador();
        return exportador.exportar(rondasCt);
    }
}

// Salida esperada:
//   Texto: CT=7
//   CSV: equipo,rondas;CT,7
