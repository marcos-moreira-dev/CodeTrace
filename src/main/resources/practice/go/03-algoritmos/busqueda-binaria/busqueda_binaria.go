// CodeTrace | Referencia: Go 1.24
// Ejecutar: go run busqueda_binaria.go
// Desde la carpeta del ejercicio, en una copia.

package main
import "fmt"
/*
Cliente de búsqueda binaria con slice de enteros ordenado.
El intervalo semiabierto [inicio, fin) se reduce progresivamente.
La complejidad es O(log n) tiempo, O(1) memoria auxiliar.
*/
// Reduce un intervalo semiabierto de candidatos hasta hallar la clave o agotar la región.
func buscar(datos []int, objetivo int) int {
    lo, hi := 0, len(datos)
    for lo < hi {
        mid := lo + (hi-lo)/2
        if datos[mid] == objetivo { return mid }
        // Excluye los índices cuyo orden impide contener el objetivo.
        if datos[mid] < objetivo { lo = mid + 1 } else { hi = mid }
    }
    return -1
}
// Ejemplifica una búsqueda exitosa en cinco elementos ordenados.
func main() { fmt.Println(buscar([]int{2, 4, 8, 16, 32}, 16)) }

// Salida esperada:
//   3
