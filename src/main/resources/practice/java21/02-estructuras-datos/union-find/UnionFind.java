// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . UnionFind.java MainUnionFind.java
// Ejecutar: java -cp . codetrace.practica.estructuras.unionfind.MainUnionFind

package codetrace.practica.estructuras.unionfind;

/**
 * Conjuntos disjuntos DSU (Disjoint Set Union).
 * Compresión de caminos + unión por tamaño: coste amortizado
 * O(alfa(n)), prácticamente constante para entradas reales.
 * No confundir con una estructura para hallar caminos de un grafo.
 */
public final class UnionFind {
    private final int[] padre, tamanio;
    private int componentes;
    // Inicializa cada elemento como representante de un conjunto de tamaño uno.
    public UnionFind(int n) {
        if(n<=0)throw new IllegalArgumentException("n");
        padre=new int[n]; tamanio=new int[n]; componentes=n;
        for(int i=0;i<n;i++){padre[i]=i;tamanio[i]=1;}
    }
    // Busca la raíz del conjunto y acorta el camino de los nodos visitados.
    public int representante(int x) {
        if(padre[x]!=x)padre[x]=representante(padre[x]);
        return padre[x];
    }
    // Fusiona dos conjuntos distintos enlazando la raíz del menor a la del mayor.
    public boolean unir(int a,int b) {
        int ra=representante(a),rb=representante(b);
        // Evita repetir una unión y decrementar erróneamente el contador de componentes.
        if(ra==rb)return false;
        if(tamanio[ra]<tamanio[rb]){int t=ra;ra=rb;rb=t;}
        // Conserva la raíz elegida y actualiza su tamaño y la cantidad de componentes.
        padre[rb]=ra;tamanio[ra]+=tamanio[rb];componentes--;
        return true;
    }
    // Comprueba pertenencia al mismo conjunto comparando representantes.
    public boolean conectados(int a,int b) {
        return representante(a)==representante(b);
    }
    // Consulta el número de conjuntos disjuntos actuales.
    public int componentes() { return componentes; }
}

// Salida esperada:
//   Componentes: 3
