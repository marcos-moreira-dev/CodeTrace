// CodeTrace | Referencia: Go 1.24
// Ejecutar: go run bfs_grafo.go
// Desde la carpeta del ejercicio, en una copia.

package main
import "fmt"

/*
Cliente BFS de un grafo representado por map[string][]string.

La cola se recorre con índice, evitando desplazar elementos.
Un conjunto de visitados se simula con map[string]bool.
Con lista de adyacencia, complejidad O(V+E) tiempo, O(V) espacio.
*/
// Explora vértices alcanzables por niveles y conserva el orden de descubrimiento.
func bfs(g map[string][]string, origen string) []string {
    vistos := map[string]bool{origen:true}
    cola := []string{origen}
    salida := []string{}
    for i:=0; i<len(cola); i++ {
        v:=cola[i]
        salida=append(salida, v)
        for _, w:=range g[v] {
            // Marca al encolar para evitar introducir el mismo vértice varias veces.
            if !vistos[w] { vistos[w]=true; cola=append(cola,w) }
        }
    }
    return salida
}
// Construye un grafo pequeño y muestra el recorrido desde A.
func main() {
    g:=map[string][]string{"A":{"B","C"}, "B":{"D"}, "C":{"E"}, "D":{}, "E":{}}
    fmt.Println(bfs(g, "A"))
}

// Salida esperada:
//   [A B C D E]
