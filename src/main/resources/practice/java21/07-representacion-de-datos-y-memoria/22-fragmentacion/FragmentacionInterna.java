// Tema:
// Cuando se asigna una unidad fija mayor que la solicitud, parte del espacio reservado
// queda sin utilizar dentro del bloque.
// Modalidad: simulación conceptual; no administra memoria real.
// Compilar: javac --release 21 -encoding UTF-8 FragmentacionInterna.java
// Ejecutar: java FragmentacionInterna

public class FragmentacionInterna {
    // Calcula el espacio desperdiciado dentro de las unidades de asignación reservadas.
    public static void main(String[] args) {
        int unidad = 8, solicitado = 10;
        // Redondea la cantidad solicitada hacia arriba para obtener suficientes unidades completas.
        int bloques = (solicitado + unidad - 1) / unidad;
        System.out.println(bloques * unidad - solicitado);
    }
}

// Salida esperada:
// 6
