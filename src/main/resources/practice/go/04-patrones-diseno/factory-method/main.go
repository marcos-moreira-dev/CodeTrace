// CodeTrace | Referencia: Go 1.23+, Factory Method por interfaces
// Ejecutar: go run exportador.go fabrica.go main.go
// Desde la carpeta del ejercicio, en una copia.

package main
import "fmt"
// Consume el creador y el producto mediante sus contratos, sin construir directamente el exportador.
func main() {
    var fabrica Fabrica = FabricaTexto{}
    fmt.Println(fabrica.Crear().Exportar("Factura 001"))
}

// Salida esperada:
//   TEXTO: Factura 001
