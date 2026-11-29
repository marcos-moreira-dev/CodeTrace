// Tema:
// Modelo redo-only con checkpoint y log en memoria: cada cambio se registra antes de publicarse, y un marcador commit confirma la transacción. Tras una caída simulada se parte del checkpoint y se rehacen solo cambios confirmados. Se supone un identificador nuevo por transacción, sin escrituras concurrentes conflictivas. No demuestra fsync, durabilidad física ni recuperación general de un motor.
// Modalidad: modelo teórico; no es un motor de bases de datos.
// Compilar: javac --release 21 -encoding UTF-8 EntradaLog.java AlmacenSimulado.java MainRecuperacion.java
// Ejecutar: java MainRecuperacion

import java.util.*;

public class AlmacenSimulado {
    private final Map<String,Integer> checkpoint;
    private final List<EntradaLog> log = new ArrayList<>();
    private Map<String,Integer> datos;

    // Separa el checkpoint estable del estado de datos que puede perderse en una caída simulada.
    public AlmacenSimulado(Map<String,Integer> inicial) {
        checkpoint = new HashMap<>(inicial);
        datos = new HashMap<>(inicial);
    }
    // Añade una operación pendiente al log sin publicarla todavía en el estado visible.
    public void registrar(int tx, String clave, int valor) {
        if (confirmada(tx)) throw new IllegalStateException("Transaccion cerrada");
        log.add(EntradaLog.cambio(tx, clave, valor));
    }
    // Registra la confirmación antes de reconstruir el estado con los cambios confirmados.
    public void commit(int tx) {
        if (confirmada(tx)) throw new IllegalStateException("Transaccion cerrada");
        log.add(EntradaLog.confirmar(tx));
        recuperar();
    }
    // Busca el marcador que identifica una transacción ya cerrada.
    private boolean confirmada(int tx) {
        for (EntradaLog e : log) if (e.commit() && e.transaccion() == tx) return true;
        return false;
    }
    // Reconstruye el estado desde el checkpoint y rehace solo las operaciones confirmadas.
    public void recuperar() {
        // Identifica primero qué transacciones alcanzaron commit.
        Set<Integer> confirmadas = new HashSet<>();
        for (EntradaLog e : log) if (e.commit()) confirmadas.add(e.transaccion());
        // Reproduce los cambios en orden del log sobre una copia del checkpoint.
        Map<String,Integer> nueva = new HashMap<>(checkpoint);
        for (EntradaLog e : log)
            if (!e.commit() && confirmadas.contains(e.transaccion()))
                nueva.put(e.clave(), e.valor());
        datos = nueva;
    }
    // Descarta los datos visibles y prueba la recuperación a partir del historial conservado.
    public void simularCaida() { datos = new HashMap<>(); recuperar(); }
    // Consulta el estado visible, que excluye transacciones sin confirmar.
    public int leer(String clave) { return datos.get(clave); }
}

// Salida esperada:
// Pan: 15
// Leche: 8
