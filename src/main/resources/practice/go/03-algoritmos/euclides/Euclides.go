// CodeTrace | Referencia: Go 1.24.
// Ejecutar: go run Euclides.go
// Desde la carpeta del ejercicio, en una copia.

package main
import "fmt"
// Calcula el máximo común divisor de enteros positivos mediante reducciones sucesivas.
func mcd(a, b int) int {
    // Sustituye los operandos por divisor y resto, conservando el máximo común divisor.
    for b != 0 { a, b = b, a%b }
    return a
}
// Muestra el divisor común máximo de dos números concretos.
func main() { fmt.Println("MCD:", mcd(48, 18)) }

// Salida esperada:
//   MCD: 6
