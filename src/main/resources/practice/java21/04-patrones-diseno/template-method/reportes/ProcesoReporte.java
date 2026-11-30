// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Informe del torneo que se publica con formatos diferentes.
// Patrón template-method: Fijar el proceso común y personalizar sus pasos concretos.
// Glosario: Reporte: resumen de datos de las rondas, no instrucciones tácticas.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainTemplateMethod.java ProcesoReporte.java ReporteCsv.java ReporteTexto.java
// Ejecutar: java -cp . codetrace.practica.patrones.templatemethod.MainTemplateMethod

package codetrace.practica.patrones.templatemethod;

/**
 * Template Method: el algoritmo global es final y los pasos varían.
 * Las subclases no pueden alterar el orden de validación y formato.
 */
public abstract class ProcesoReporte {
    // Método plantilla: fija la validación y la secuencia de pasos que ninguna subclase puede reemplazar.
    public final String ejecutar(String titulo,int total) {
        if(titulo==null||titulo.isBlank()||total<0)
            throw new IllegalArgumentException("Reporte inválido");
        return encabezado(titulo)+detalle(total)+pie();
    }
    // Punto de extensión obligatorio para representar el encabezado.
    protected abstract String encabezado(String titulo);
    // Punto de extensión obligatorio para representar los datos del reporte.
    protected abstract String detalle(int total);
    // Paso opcional que ofrece un comportamiento predeterminado a las subclases.
    protected String pie(){return "\n";} // Hook opcional.
}

// Salida esperada:
//   == ventas ==
//   Total: 15
//   titulo,total
//   ventas,15
