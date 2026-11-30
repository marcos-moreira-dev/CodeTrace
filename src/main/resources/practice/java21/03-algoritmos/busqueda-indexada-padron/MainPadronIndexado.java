// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Persona.java Padron.java MainPadronIndexado.java
// Ejecutar: java codetrace.practica.padron.MainPadronIndexado
// Medir: java codetrace.practica.padron.MainPadronIndexado --medir
// Desde una copia de la carpeta del ejercicio.

package codetrace.practica.padron;

import java.util.function.IntSupplier;

// Compara búsquedas sobre el mismo padrón ficticio, sin usar datos personales reales.
public final class MainPadronIndexado {
    private static final String NOMBRE = "GARCIA ANA";
    private static void comprobar(boolean condicion) {
        if (!condicion) throw new AssertionError("Resultado incorrecto");
    }

    // Repite consultas y acumula resultados para que el trabajo no quede sin utilizar.
    // El tiempo incluye la llamada y la medición; no es una prueba estadística de rendimiento.
    private static void medir(String etiqueta, IntSupplier consulta) {
        long suma = 0;
        for (int i = 0; i < 10; i++) suma += consulta.getAsInt();
        long inicio = System.nanoTime();
        for (int i = 0; i < 50; i++) suma += consulta.getAsInt();
        System.out.printf("%s: %.3f ms (control=%d)%n", etiqueta,
                (System.nanoTime() - inicio) / 1e6, suma);
    }

    // Sin argumentos produce una salida reproducible; --medir amplía el volumen.
    public static void main(String[] args) {
        boolean medir = args.length == 1 && args[0].equals("--medir");
        int copias = medir ? 10000 : 1;
        long inicio = System.nanoTime();
        Padron p = new Padron(copias, false);
        Padron s = new Padron(copias, true);
        long preparacion = System.nanoTime() - inicio;
        int posicion = 5 * copias;
        long id = p.acceder(posicion).identificador(), idSesgado = s.acceder(posicion).identificador();
        var l = p.lineal(NOMBRE);
        var b = p.binaria(NOMBRE);
        var r = p.indexada(NOMBRE);
        var bi = p.binariaId(id);
        var in = p.interpolacion(id);
        var h = p.hash(id);
        var is = s.interpolacion(idSesgado);
        comprobar(l.inicio() == 4 * copias && l.fin() == 6 * copias);
        comprobar(l.inicio() == b.inicio() && l.fin() == b.fin()
                && b.inicio() == r.inicio() && b.fin() == r.fin());
        comprobar(bi.posicion() == posicion && in.posicion() == posicion
                && h.posicion() == posicion && is.posicion() == posicion);
        comprobar(p.binaria("GARCIA ALBA").cantidad() == 0
                && p.lineal("ZZ AUSENTE").cantidad() == 0 && p.indexada("ZZ AUSENTE").cantidad() == 0);
        comprobar(p.hash(-1).posicion() == -1 && p.binariaId(-1).posicion() == -1
                && p.interpolacion(-1).posicion() == -1 && p.acceder(-1) == null);
        comprobar(p.combinar(NOMBRE, id) != null && p.combinar("GARCIA PEDRO", id) == null);
        System.out.printf("Nombre %s: posiciones [%d,%d)%n", NOMBRE, l.inicio(), l.fin());
        System.out.println("Lineal: " + l.comparaciones() + " comparaciones");
        System.out.println("Binaria: " + b.comparaciones() + " comparaciones");
        System.out.println("Prefijo GA + binaria: " + r.comparaciones() + " comparaciones");
        System.out.printf("Identificador uniforme: %d -> posicion %d%n", id, posicion);
        System.out.println("Binaria numerica: " + bi.pasos() + " comparaciones");
        System.out.println("Interpolacion uniforme: " + in.pasos() + " comparaciones");
        System.out.println("Hash: " + h.pasos() + " sondeos");
        System.out.println("Interpolacion sesgada: " + is.pasos() + " comparaciones");
        System.out.println("Nombre e identificador: " + p.combinar(NOMBRE, id).nombre());
        System.out.println("Acceso directo: posicion " + posicion);
        System.out.println("Consultas ausentes y homonimos: OK");
        if (medir) {
            System.out.printf("Registros: %d; construir ambos padrones: %.3f ms%n",
                    p.cantidad(), preparacion / 1e6);
            System.out.printf("Indices por padron: %d claves, %d casillas hash, 1352 limites%n",
                    p.cantidad(), p.capacidadHash());
            medir("Lineal", () -> p.lineal(NOMBRE).cantidad());
            medir("Binaria", () -> p.binaria(NOMBRE).cantidad());
            medir("Prefijo + binaria", () -> p.indexada(NOMBRE).cantidad());
            medir("Binaria ID", () -> p.binariaId(id).posicion());
            medir("Interpolacion uniforme", () -> p.interpolacion(id).posicion());
            medir("Interpolacion sesgada", () -> s.interpolacion(idSesgado).posicion());
            medir("Hash", () -> p.hash(id).posicion());
        }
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
