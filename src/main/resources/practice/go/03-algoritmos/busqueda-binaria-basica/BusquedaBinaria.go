// CodeTrace | Referencia: Go 1.24.
// Ejecutar: go run BusquedaBinaria.go
// Desde la carpeta del ejercicio, en una copia.

package main
import "fmt"
// Busca una clave en un slice ordenado reduciendo un intervalo cerrado de índices.
func buscar(datos []int, objetivo int) int {
    izquierda, derecha := 0, len(datos)-1
    for izquierda <= derecha {
        medio := izquierda + (derecha-izquierda)/2
        if datos[medio] == objetivo { return medio }
        // Descarta la mitad incompatible con el orden; termina cuando no quedan candidatos.
        if datos[medio] < objetivo { izquierda = medio+1 } else { derecha = medio-1 }
    }
    return -1
}
// Comprueba el índice de una clave existente en la secuencia.
func main() { fmt.Println(buscar([]int{2,4,8,12,16}, 12)) }

// Salida esperada:
//   3
