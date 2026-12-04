// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d "$env:TEMP\ct-java21" (Get-ChildItem -Recurse -Filter *.java).FullName
// Ejecutar: java -cp "$env:TEMP\ct-java21" codetrace.practica.monedas.MainMonedas
package codetrace.practica.monedas;

/**
 * Cliente: cuando una elección local no garantiza el mejor resultado.
 *
 * <p>Con denominaciones 1, 3 y 4 para formar 6, tomar la moneda más grande
 * primero selecciona 4+1+1 (tres monedas). Programación dinámica calcula
 * el mínimo de dos monedas, 3+3, mediante estados que reutilizan respuestas
 * para montos anteriores.
 *
 * <p>Este caso permite comparar un algoritmo voraz, O(k log k) para ordenar
 * k denominaciones, frente a DP O(m*k) tiempo y O(m) memoria para monto m.
 * El cliente solo prepara datos y muestra el contraste: no realiza DP.
 */
public final class MainMonedas {
    private MainMonedas() {}

    public static void main(String[] args) {
        int[] monedas = {1, 3, 4};
        int monto = 6;
        System.out.println("Voraz: " + Monedas.voraz(monedas, monto));
        System.out.println("Óptimo DP: " + Monedas.dinamica(monedas, monto));

        // El voraz puede fallar incluso cuando existe una combinación.
        int[] alternativas = {3, 4};
        if (Monedas.voraz(alternativas, 6) != -1
                || Monedas.dinamica(alternativas, 6) != 2) {
            throw new AssertionError("Contraejemplo voraz");
        }
    }
}

/*
 * Salida esperada de consola:
 *   Voraz: 3
 *   Óptimo DP: 2
 * Para formar 6, el voraz usa 4+1+1 y la solución óptima usa 3+3.
 */

/*
 * CodeTrace | EJEMPLO DE CONSOLA (practica)
 * 
 * Ejemplo en consola (PowerShell; desde la carpeta del lenguaje):
 *   $out=Join-Path $env:TEMP "ct-practica-java"
 *   New-Item -ItemType Directory -Force -Path $out | Out-Null
 *   javac --release 21 -encoding UTF-8 -d $out (Get-ChildItem -Recurse -Filter *.java).FullName
 *   java -cp $out codetrace.practica.monedas.MainMonedas
 * Salida esperada:
 *   Voraz: 3
 *   Óptimo DP: 2
 * CodeTrace | FIN EJEMPLO DE CONSOLA
 */
