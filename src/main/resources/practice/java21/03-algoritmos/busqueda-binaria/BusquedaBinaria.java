// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Sin main: es una clase o interfaz para compilar y reutilizar.
// Compilar: javac --release 21 -encoding UTF-8 -d . BusquedaBinaria.java MainBusquedaBinaria.java
// Ejecutar: java MainBusquedaBinaria
// Desde la carpeta del ejercicio, en una copia.

// Busca una clave en un arreglo ascendente sin explorar todos sus elementos.
public final class BusquedaBinaria {
    // Devuelve el índice de una coincidencia, o -1 si el rango candidato se agota.
    public static int buscar(int[] ordenados, int objetivo) {
        int izquierda = 0;
        int derecha = ordenados.length - 1;
        // El objetivo, si existe, debe estar dentro de los límites inclusivos.
        while (izquierda <= derecha) {
            // Calcula el centro sin sumar directamente los dos extremos, evitando desbordamiento.
            int medio = izquierda + (derecha - izquierda) / 2;
            if (ordenados[medio] == objetivo) return medio;
            // Descarta la mitad que no puede contener la clave según el orden ascendente.
            if (ordenados[medio] < objetivo) izquierda = medio + 1;
            else derecha = medio - 1;
        }
        return -1;
    }
}

// Salida esperada:
//   Índice: 4; inexistente: -1
