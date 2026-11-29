// Tema:
// La tabla asigna páginas virtuales a marcos físicos del modelo. -1 representa una página
// no presente; no se manipula la MMU real.
// Modalidad: simulación conceptual; no administra memoria real.
// Compilar: javac --release 21 -encoding UTF-8 DireccionVirtual.java TablaPaginas.java MainTraduccion.java
// Ejecutar: java MainTraduccion

class TablaPaginas {
    final int[] marcos;

    // Establece el mapeo entre índices de páginas y números de marcos físicos simulados.
    TablaPaginas(int[] marcos) {
        this.marcos = marcos;
    }

    // Busca el marco de la página y conserva su desplazamiento al construir la dirección física.
    int traducir(DireccionVirtual d, int tamano) {
        int marco = marcos[d.pagina];
        // La ausencia de marco representa un fallo de página en este modelo.
        if (marco < 0) return -1;
        return marco * tamano + d.desplazamiento;
    }
}

// Salida esperada:
// Pagina: 2
// Desplazamiento: 3
// Fisica: 43
// Fallo de pagina
