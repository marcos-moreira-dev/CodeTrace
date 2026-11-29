// Tema:
// Buffer circular de capacidad fija: libres cuenta huecos, ocupados cuenta datos, mutex protege índices. Si se interrumpe la espera del mutex se devuelve el permiso reservado; un centinela termina al consumidor.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 BufferCircular.java Productor.java Consumidor.java MainProductorConsumidor.java
// Ejecutar: java MainProductorConsumidor

import java.util.concurrent.Semaphore;

public class BufferCircular {
    private final int[] datos;
    private int entrada, salida;
    private final Semaphore libres, ocupados = new Semaphore(0), mutex = new Semaphore(1);

    // Inicializa una cola acotada: todos los huecos están libres y no hay elementos disponibles.
    public BufferCircular(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException("Capacidad");
        datos = new int[capacidad];
        libres = new Semaphore(capacidad);
    }

    // Reserva espacio, inserta bajo exclusión mutua y anuncia que existe un elemento nuevo.
    public void poner(int n) throws InterruptedException {
        // Aplica contrapresión al productor cuando no queda capacidad libre.
        libres.acquire();
        try { mutex.acquire(); }
        // Si no se consigue entrar en la sección crítica, devuelve la reserva para no perder capacidad.
        catch (InterruptedException e) { libres.release(); throw e; }
        try {
            datos[entrada] = n;
            // Avanza circularmente el índice de inserción dentro del arreglo fijo.
            entrada = (entrada + 1) % datos.length;
        } finally { mutex.release(); }
        ocupados.release();
    }

    // Reserva un elemento disponible, lo extrae en orden FIFO y devuelve un hueco al productor.
    public int sacar() throws InterruptedException {
        // Impide consumir mientras no exista un elemento disponible.
        ocupados.acquire();
        try { mutex.acquire(); }
        catch (InterruptedException e) { ocupados.release(); throw e; }
        int n;
        try {
            n = datos[salida];
            // Avanza el índice de extracción sin desplazar los elementos restantes.
            salida = (salida + 1) % datos.length;
        } finally { mutex.release(); }
        libres.release();
        return n;
    }
}

// Salida esperada:
// Suma: 10
