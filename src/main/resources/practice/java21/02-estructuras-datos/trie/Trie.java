// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Trie.java MainTrie.java
// Ejecutar: java -cp . codetrace.practica.estructuras.trie.MainTrie

package codetrace.practica.estructuras.trie;

import java.util.HashMap;
import java.util.Map;

/**
 * Trie (árbol de prefijos) por caracteres UTF-16 de String Java.
 * Insertar y buscar palabra O(L) operaciones sobre un mapa, L
 * longitud de la cadena; espacio proporcional a caracteres/nodos.
 * Para Unicode fuera del BMP, un trie de code points sería distinto.
 */
public final class Trie {
    // Representa un prefijo y registra si también corresponde a una palabra completa.
    private static final class Nodo {
        Map<Character,Nodo> hijos = new HashMap<>();
        boolean fin;
    }
    private final Nodo raiz=new Nodo();

    // Reutiliza los prefijos existentes y crea únicamente los nodos de caracteres que faltan.
    public void insertar(String palabra) {
        if (palabra==null) throw new IllegalArgumentException("null");
        Nodo actual=raiz;
        for(char c:palabra.toCharArray())
            actual=actual.hijos.computeIfAbsent(c,k->new Nodo());
        // Marca el final de palabra sin afectar otros caminos que continúen desde ese nodo.
        actual.fin=true;
    }
    // Sigue los caracteres del texto hasta encontrar el nodo del prefijo o detectar ausencia.
    private Nodo nodo(String texto) {
        if(texto==null)throw new IllegalArgumentException("null");
        Nodo actual=raiz;
        for(char c:texto.toCharArray()) {
            actual=actual.hijos.get(c);
            if(actual==null)return null;
        }
        return actual;
    }
    // Exige tanto el camino de caracteres como la marca de palabra completa.
    public boolean contiene(String palabra) {
        Nodo n=nodo(palabra); return n!=null&&n.fin;
    }
    // Comprueba la existencia del camino de prefijo sin exigir marca de fin.
    public boolean comienzaCon(String prefijo) { return nodo(prefijo)!=null; }
}

// Salida esperada:
//   Prefijo 'cas': true
