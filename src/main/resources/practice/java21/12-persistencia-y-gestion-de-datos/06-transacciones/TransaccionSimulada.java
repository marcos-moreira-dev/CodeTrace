// Tema:
// Atomicidad didáctica: preparar cambios en una copia privada, validar fondos y publicar ambos saldos juntos al confirmar. Rollback descarta el borrador. Sin concurrencia, disco ni garantías ACID reales.
// Modalidad: modelo teórico; no es un motor de bases de datos.
// Compilar: javac --release 21 -encoding UTF-8 Cuenta.java TransaccionSimulada.java MainTransaccion.java
// Ejecutar: java MainTransaccion

public class TransaccionSimulada {
    private Cuenta[] estado;
    private Cuenta[] borrador;

    // Inicializa el estado confirmado con las dos cuentas del escenario.
    public TransaccionSimulada(Cuenta a, Cuenta b) { estado = new Cuenta[]{a, b}; }
    // Crea un borrador privado a partir del estado confirmado para aislar los cambios pendientes.
    public void comenzar() {
        if (borrador != null) throw new IllegalStateException("Transaccion activa");
        borrador = estado.clone();
    }
    // Valida los fondos y modifica ambos saldos en el borrador, conservando el total de dinero.
    public void transferir(int importe) {
        if (borrador == null) throw new IllegalStateException("Sin transaccion");
        Cuenta a = borrador[0], b = borrador[1];
        if (importe <= 0 || importe > a.saldoCentavos())
            throw new IllegalArgumentException("Fondos");
        int nuevoB = Math.addExact(b.saldoCentavos(), importe);
        borrador[0] = new Cuenta(a.nombre(), a.saldoCentavos() - importe);
        borrador[1] = new Cuenta(b.nombre(), nuevoB);
    }
    // Publica el borrador completo como nuevo estado confirmado.
    public void commit() {
        if (borrador == null) throw new IllegalStateException("Sin transaccion");
        estado = borrador;
        borrador = null;
    }
    // Descarta todos los cambios pendientes sin modificar el último estado confirmado.
    public void rollback() { borrador = null; }
    // Entrega una copia del arreglo confirmado para impedir que el cliente sustituya sus elementos.
    public Cuenta[] estado() { return estado.clone(); }
}

// Salida esperada:
// 700 800
// Rollback
// 700 800
