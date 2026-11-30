// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . HashAbierto.java MainHashAbierto.java
// Ejecutar: java -cp . codetrace.practica.estructuras.hashabierto.MainHashAbierto

package codetrace.practica.estructuras.hashabierto;

/**
 * Tabla hash con DIRECCIONAMIENTO ABIERTO y probing lineal.
 * Esta unidad contrasta con la tabla de encadenamiento. Se usa
 * capacidad fija sin borrados ni resize: la búsqueda debe detenerse
 * al encontrar celda vacía o después de inspeccionar capacidad.
 * Promedio O(1) con factor de carga bajo; peor O(n).
 */
public final class HashAbierto {
    private final String[] claves;
    private final int[] valores;
    private int cantidad;
    // Reserva las celdas de una tabla sin redimensionamiento ni borrado.
    public HashAbierto(int capacidad) {
        if(capacidad<=0)throw new IllegalArgumentException("Capacidad");
        claves=new String[capacidad];valores=new int[capacidad];
    }
    // Inserta o actualiza una clave recorriendo posiciones consecutivas desde su índice hash.
    public void poner(String clave,int valor) {
        if(clave==null)throw new IllegalArgumentException("null");
        int inicio=Math.floorMod(clave.hashCode(),claves.length);
        for(int paso=0;paso<claves.length;paso++) {
            // Reutiliza el inicio del arreglo al llegar al extremo.
            int i=(inicio+paso)%claves.length;
            if(claves[i]==null) {
                claves[i]=clave;valores[i]=valor;cantidad++;return;
            }
            if(claves[i].equals(clave)){valores[i]=valor;return;}
        }
        throw new IllegalStateException("Tabla llena");
    }
    // Localiza la clave mediante el mismo sondeo; una celda vacía permite concluir ausencia porque no hay borrados.
    public Integer buscar(String clave) {
        int inicio=Math.floorMod(clave.hashCode(),claves.length);
        for(int paso=0;paso<claves.length;paso++) {
            int i=(inicio+paso)%claves.length;
            if(claves[i]==null)return null;
            if(claves[i].equals(clave))return valores[i];
        }
        return null;
    }
    // Devuelve el número de celdas ocupadas.
    public int cantidad(){return cantidad;}
}

// Salida esperada:
//   Tabla llena controlada
