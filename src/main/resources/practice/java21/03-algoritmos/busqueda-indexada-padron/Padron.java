// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Persona.java Padron.java MainPadronIndexado.java
// Ejecutar: java codetrace.practica.padron.MainPadronIndexado
// Medir: java codetrace.practica.padron.MainPadronIndexado --medir
// Desde una copia de la carpeta del ejercicio.

package codetrace.practica.padron;

import java.util.Arrays;
import java.util.Comparator;

// Conserva un arreglo alfabético y tres índices auxiliares sobre los mismos registros.
public final class Padron {
    private static final String[] NOMBRES = {
        "ANDRADE ANA", "AVILA PEDRO", "BENITEZ CARLOS", "CASTRO DANIEL",
        "GARCIA ANA", "GARCIA ANA", "GARCIA PEDRO", "MENDOZA LUIS",
        "MOREIRA JOSE", "PEREZ ELENA", "RODRIGUEZ MARIA", "ZAMBRANO PABLO"
    };
    private final Persona[] personas;
    private final int[] inicio = new int[26 * 26], fin = new int[26 * 26];
    private final Clave[] porId;
    private final int[] tabla;
    private record Clave(long id, int posicion) {}
    public record Rango(int inicio, int fin, int comparaciones) {
        public int cantidad() { return fin - inicio; }
    }
    public record Hallazgo(int posicion, int pasos) {}

    // Genera homónimos y permuta los identificadores; su orden no coincide con el alfabético.
    // El índice numérico puede contener claves equidistantes o cuadráticas (sesgadas).
    public Padron(int copias, boolean sesgado) {
        if (copias < 1 || copias > 10000) throw new IllegalArgumentException("Copias: 1..10000");
        int n = NOMBRES.length * copias;
        personas = new Persona[n];
        porId = new Clave[n];
        int capacidad = 1;
        while (capacidad < 2 * n) capacidad *= 2;
        tabla = new int[capacidad];
        Arrays.fill(tabla, -1);
        Arrays.fill(inicio, -1);
        for (int i = 0; i < n; i++) {
            long k = (n - 1 - i + n / 3) % n;
            long id = 1000 + (sesgado ? k * k : 7 * k);
            String nombre = NOMBRES[i / copias];
            personas[i] = new Persona(nombre, id);
            porId[i] = new Clave(id, i);
            int prefijo = prefijo(nombre);
            if (inicio[prefijo] == -1) inicio[prefijo] = i;
            fin[prefijo] = i + 1;
            int casilla = (int) (id % tabla.length);
            while (tabla[casilla] != -1) casilla = (casilla + 1) % tabla.length;
            tabla[casilla] = i;
        }
        // La búsqueda numérica necesita su propio orden, sin alterar el orden por nombre.
        Arrays.sort(porId, Comparator.comparingLong(Clave::id));
    }

    // Acceso por posición válida: no busca ni compara nombres.
    public Persona acceder(int posicion) {
        return posicion >= 0 && posicion < personas.length ? personas[posicion] : null;
    }
    public int cantidad() { return personas.length; }
    public int capacidadHash() { return tabla.length; }

    // Recorre todos los registros para obtener todas las coincidencias, incluso homónimos.
    public Rango lineal(String nombre) {
        int primero = -1, ultimo = -1;
        for (int i = 0; i < personas.length; i++) {
            if (personas[i].nombre().equals(nombre)) {
                if (primero == -1) primero = i;
                ultimo = i + 1;
            }
        }
        return new Rango(primero, ultimo, personas.length);
    }

    // Dos límites binarios delimitan todas las coincidencias sin recorrer los homónimos.
    private Rango limites(String nombre, int desde, int hasta) {
        int pasos = 0;
        int a = desde, b = hasta;
        while (a < b) {
            int m = a + (b - a) / 2;
            pasos++;
            if (personas[m].nombre().compareTo(nombre) < 0) a = m + 1;
            else b = m;
        }
        int primero = a;
        a = desde;
        b = hasta;
        while (a < b) {
            int m = a + (b - a) / 2;
            pasos++;
            if (personas[m].nombre().compareTo(nombre) <= 0) a = m + 1;
            else b = m;
        }
        return primero == a ? new Rango(-1, -1, pasos) : new Rango(primero, a, pasos);
    }
    public Rango binaria(String nombre) { return limites(nombre, 0, personas.length); }

    // Codifica dos letras ASCII A-Z como índice directo en 676 regiones.
    private static int prefijo(String nombre) {
        if (nombre.length() < 2) return -1;
        int a = nombre.charAt(0) - 'A', b = nombre.charAt(1) - 'A';
        return a >= 0 && a < 26 && b >= 0 && b < 26 ? a * 26 + b : -1;
    }

    // El índice reduce el intervalo candidato; no sustituye la comparación de la clave.
    public Rango indexada(String nombre) {
        int p = prefijo(nombre);
        if (p < 0) return binaria(nombre);
        return inicio[p] < 0 ? new Rango(-1, -1, 0) : limites(nombre, inicio[p], fin[p]);
    }

    // Busca un identificador en el índice numérico ordenado.
    public Hallazgo binariaId(long id) {
        int a = 0, b = porId.length - 1, pasos = 0;
        while (a <= b) {
            int m = a + (b - a) / 2;
            pasos++;
            if (porId[m].id() == id) return new Hallazgo(porId[m].posicion(), pasos);
            if (porId[m].id() < id) a = m + 1;
            else b = m - 1;
        }
        return new Hallazgo(-1, pasos);
    }

    // Estima una posición por la distancia numérica; el sesgo puede degradar la búsqueda.
    // Cada paso cuenta una clave inspeccionada, no las comprobaciones de los extremos.
    public Hallazgo interpolacion(long id) {
        int a = 0, b = porId.length - 1, pasos = 0;
        while (a <= b && id >= porId[a].id() && id <= porId[b].id()) {
            long min = porId[a].id(), max = porId[b].id();
            int m = min == max ? a : a + (int) ((id - min) * (b - a) / (max - min));
            pasos++;
            if (porId[m].id() == id) return new Hallazgo(porId[m].posicion(), pasos);
            if (porId[m].id() < id) a = m + 1;
            else b = m - 1;
        }
        return new Hallazgo(-1, pasos);
    }

    // Tabla hash con direccionamiento abierto: sondeos lineales para resolver colisiones.
    // La ocupación inferior a 0.5 favorece el coste medio constante, no lo garantiza.
    public Hallazgo hash(long id) {
        int casilla = (int) Math.floorMod(id, (long) tabla.length);
        for (int pasos = 1; pasos <= tabla.length; pasos++) {
            int p = tabla[casilla];
            if (p == -1) return new Hallazgo(-1, pasos);
            if (personas[p].identificador() == id) return new Hallazgo(p, pasos);
            casilla = (casilla + 1) % tabla.length;
        }
        return new Hallazgo(-1, tabla.length);
    }

    // Con ambas claves, el identificador localiza y el nombre verifica la identidad.
    public Persona combinar(String nombre, long id) {
        Persona p = acceder(hash(id).posicion());
        return p != null && p.nombre().equals(nombre) ? p : null;
    }
}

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
