// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Persona.java Padron.java MainPadronIndexado.java
// Ejecutar: java codetrace.practica.padron.MainPadronIndexado
// Medir: java codetrace.practica.padron.MainPadronIndexado --medir
// Desde una copia de la carpeta del ejercicio.

package codetrace.practica.padron;

// El identificador es una clave independiente de la posición alfabética.
public record Persona(String nombre, long identificador) {}

// Salida esperada (sin --medir):
//   Nombre GARCIA ANA: posiciones [4,6)
//   Lineal: 12 comparaciones
//   Binaria: 7 comparaciones
//   Prefijo GA + binaria: 4 comparaciones
//   Identificador uniforme: 1070 -> posicion 5
//   Binaria numerica: 3 comparaciones
//   Interpolacion uniforme: 1 comparaciones
//   Hash: 1 sondeos
//   Interpolacion sesgada: 2 comparaciones
//   Nombre e identificador: GARCIA ANA
//   Acceso directo: posicion 5
//   Consultas ausentes y homonimos: OK
