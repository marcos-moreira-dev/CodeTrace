// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ArbolAVL.java MainArbolAVL.java
// Ejecutar: java -cp . codetrace.practica.estructuras.avl.MainArbolAVL

package codetrace.practica.estructuras.avl;

import java.util.ArrayList;
import java.util.List;

/**
 * AVL: BST autoequilibrado con factor de balance entre -1 y 1.
 * Rotaciones simples y dobles restauran el invariante tras insertar.
 * Inserción/búsqueda O(log n) garantizado, espacio O(n).
 * Para entender AVL, comparar su altura con BST no balanceado.
 */
public final class ArbolAVL {
    // Conserva la clave, los hijos y la altura del subárbol para evaluar su balance.
    private static final class Nodo {
        int valor, altura=1;
        Nodo izq, der;
        // Crea una hoja de altura uno.
        Nodo(int valor) { this.valor=valor; }
    }
    private Nodo raiz;
    // Considera el subárbol vacío de altura cero.
    private int altura(Nodo n) { return n==null?0:n.altura; }
    // Recalcula la altura a partir del mayor de los dos subárboles.
    private void actualizar(Nodo n) { n.altura=1+Math.max(altura(n.izq),altura(n.der)); }
    // Mide la diferencia de alturas izquierda menos derecha.
    private int balance(Nodo n) { return altura(n.izq)-altura(n.der); }
    // Restaura el equilibrio hacia la derecha sin romper el orden del BST.
    private Nodo girarDerecha(Nodo y) {
        Nodo x=y.izq, centro=x.der;
        x.der=y; y.izq=centro;
        actualizar(y); actualizar(x); return x;
    }
    // Restaura el equilibrio hacia la izquierda conservando el subárbol intermedio.
    private Nodo girarIzquierda(Nodo x) {
        Nodo y=x.der, centro=y.izq;
        y.izq=x; x.der=centro;
        actualizar(x); actualizar(y); return y;
    }
    // Inserta respetando el orden de búsqueda y reequilibra al retornar de la recursión.
    private Nodo insertar(Nodo n,int valor) {
        if(n==null)return new Nodo(valor);
        if(valor<n.valor)n.izq=insertar(n.izq,valor);
        else if(valor>n.valor)n.der=insertar(n.der,valor);
        else return n;
        actualizar(n);
        int b=balance(n);
        // Distingue el caso izquierda-izquierda del izquierda-derecha, que necesita dos giros.
        if(b>1) {
            if(valor>n.izq.valor)n.izq=girarIzquierda(n.izq);
            return girarDerecha(n);
        }
        // Distingue el caso derecha-derecha del derecha-izquierda.
        if(b< -1) {
            if(valor<n.der.valor)n.der=girarDerecha(n.der);
            return girarIzquierda(n);
        }
        return n;
    }
    // Actualiza la raíz porque una rotación puede cambiarla.
    public void insertar(int valor) { raiz=insertar(raiz,valor); }
    // Consulta la altura almacenada de todo el árbol.
    public int altura() { return altura(raiz); }
    // Obtiene las claves ordenadas sin ejecutar otro algoritmo de ordenamiento.
    public List<Integer> inorden() {
        List<Integer> salida=new ArrayList<>();
        recorrer(raiz,salida); return salida;
    }
    // Visita subárbol izquierdo, raíz y subárbol derecho.
    private void recorrer(Nodo n,List<Integer> salida) {
        if(n==null)return;
        recorrer(n.izq,salida); salida.add(n.valor); recorrer(n.der,salida);
    }
    // Comprueba el balance y la coherencia de alturas de todos los nodos.
    public void validar() { validar(raiz); }
    // Calcula alturas reales desde las hojas y comprueba las alturas almacenadas.
    private int validar(Nodo n) {
        if(n==null)return 0;
        int a=validar(n.izq), b=validar(n.der);
        if(Math.abs(a-b)>1||n.altura!=1+Math.max(a,b))
            throw new AssertionError("AVL desbalanceado");
        return n.altura;
    }
}

// Salida esperada:
//   Altura del AVL: 4
