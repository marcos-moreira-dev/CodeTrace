// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MinHeapDidactico.java MainColaPrioridad.java
// Ejecutar: java -cp . codetrace.practica.heaps.MainColaPrioridad
package codetrace.practica.heaps;

import java.util.ArrayList;
import java.util.List;

/**
 * Montículo mínimo sobre un arreglo, sin java.util.PriorityQueue.
 *
 * <p>La relación padre-hijos depende del índice: padre=(i-1)/2,
 * hijos=2*i+1 y 2*i+2. El invariante garantiza que cada padre sea
 * menor o igual a sus hijos; no significa que el arreglo esté ordenado.
 */
public final class MinHeapDidactico {
    private final List<Integer> datos = new ArrayList<>();

    // Añade una hoja y asciende mientras su prioridad sea menor que la del padre.
    public void insertar(int numero) {
        datos.add(numero);
        int i = datos.size() - 1;
        while (i > 0) {
            int padre = (i - 1) / 2;
            if (datos.get(padre) <= datos.get(i)) break;
            intercambiar(i, padre);
            i = padre;
        }
    }

    // Retira la raíz mínima y hunde la última hoja hasta recuperar el invariante.
    public int extraerMinimo() {
        if (datos.isEmpty()) throw new IllegalStateException("Heap vacío");
        int primero = datos.get(0);
        int ultimo = datos.remove(datos.size() - 1);
        if (!datos.isEmpty()) {
            datos.set(0, ultimo);
            int i = 0;
            while (true) {
                // Identifica el menor entre el nodo y sus hijos existentes.
                int menor = i, izq = 2 * i + 1, der = izq + 1;
                if (izq < datos.size() && datos.get(izq) < datos.get(menor)) menor = izq;
                if (der < datos.size() && datos.get(der) < datos.get(menor)) menor = der;
                if (menor == i) break;
                intercambiar(i, menor);
                i = menor;
            }
        }
        return primero;
    }

    // Indica si el montículo carece de elementos.
    public boolean vacio() { return datos.isEmpty(); }

    // Permuta valores conservando la forma del árbol implícito.
    private void intercambiar(int a, int b) {
        int tmp = datos.get(a);
        datos.set(a, datos.get(b));
        datos.set(b, tmp);
    }
}

// Salida esperada:
//   1
//   2
//   5
//   7
//   9
