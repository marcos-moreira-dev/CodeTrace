// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Informe del torneo que se publica con formatos diferentes.
// Patrón template-method: Fijar el proceso común y personalizar sus pasos concretos.
// Glosario: Reporte: resumen de datos de las rondas, no instrucciones tácticas.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainTemplateMethod.java ProcesoReporte.java ReporteCsv.java ReporteTexto.java
// Ejecutar: java -cp . codetrace.practica.patrones.templatemethod.MainTemplateMethod

package codetrace.practica.patrones.templatemethod;

/**
 * Cliente Template Method: secuencia fija, pasos personalizables.
 *
 * <p>Una clase abstracta implementa ejecutar() como método FINAL:
 * valida entrada y fija el orden de los pasos. Subclases sustituyen
 * el formato. Es diferente de Strategy, donde la política se pasa
 * como una dependencia intercambiable; aquí se personaliza mediante
 * herencia. En lenguajes funcionales suele preferirse composición.
 */
public final class MainTemplateMethod {
    // Ejecuta el mismo proceso mediante dos subclases y comprueba sus formatos de salida.
    public static void main(String[] args) {
        ProcesoReporte texto=new ReporteTexto();
        ProcesoReporte csv=new ReporteCsv();
        String a=texto.ejecutar("ventas",15);
        String b=csv.ejecutar("ventas",15);
        if(!a.contains("Total: 15")||!b.contains("ventas,15"))
            throw new AssertionError("Template Method");
        System.out.println(a+b);
    }
}

/*
 * Salida esperada de consola:
 *   == ventas ==
 *   Total: 15
 *   titulo,total
 *   ventas,15
 *   (y una línea en blanco: println agrega un salto al texto que ya termina en \n)
 * Se aplican los mismos pasos de validación, encabezado, detalle y pie.
 */

