// CodeTrace | Referencia: Go 1.24
// Ejecutar: go run mochila_01.go
// Desde la carpeta del ejercicio, en una copia.

package main
import "fmt"

/*
Cliente de mochila 0/1 con programación dinámica.

La capacidad recorre valores descendentes para que cada artículo
se use a lo sumo una vez. Tiempo O(n*C), memoria O(C), donde C
es la capacidad numérica, no su longitud en bits.
*/
// Maximiza el valor total de artículos indivisibles bajo una capacidad dada.
func mochila(pesos, valores []int, capacidad int) int {
    if len(pesos) != len(valores) || capacidad < 0 { panic("Entrada") }
    // Cada celda representa el mejor valor alcanzable con esa capacidad.
    dp:=make([]int, capacidad+1)
    for i, peso:=range pesos {
        if peso<=0 || valores[i]<0 { panic("Artículo") }
        // Actualiza de mayor a menor capacidad para impedir reutilizar el artículo actual.
        for c:=capacidad; c>=peso; c-- {
            // Compara la mejor solución anterior con la obtenida al incluir este artículo.
            candidato:=dp[c-peso]+valores[i]
            if candidato>dp[c] { dp[c]=candidato }
        }
    }
    return dp[capacidad]
}
// Comprueba la selección óptima de artículos para una capacidad de ocho.
func main() { fmt.Println(mochila([]int{2,3,4,5}, []int{3,4,5,8}, 8)) }

// Salida esperada:
//   12
