// CodeTrace | Referencia: Go 1.23+, Factory Method por interfaces
// Ejecutar: go run exportador.go fabrica.go main.go
// Desde la carpeta del ejercicio, en una copia.

package main
// Abstracción de creación: los clientes no necesitan conocer el producto concreto.
type Fabrica interface { Crear() Exportador }
// Creador concreto que selecciona el exportador de texto.
type FabricaTexto struct{}
// Construye el producto y lo entrega mediante su interfaz.
func (f FabricaTexto) Crear() Exportador { return ExportadorTexto{} }

// Salida esperada:
//   TEXTO: Factura 001
