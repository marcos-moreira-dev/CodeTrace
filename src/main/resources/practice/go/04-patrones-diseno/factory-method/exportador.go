// CodeTrace | Referencia: Go 1.23+, Factory Method por interfaces
// Ejecutar: go run exportador.go fabrica.go main.go
// Desde la carpeta del ejercicio, en una copia.

package main
// Contrato del producto que desacopla su uso del formato concreto.
type Exportador interface {
    Exportar(contenido string) string
}
// Producto concreto que representa el contenido como texto.
type ExportadorTexto struct{}
// Implementa el formato que ofrece este producto.
func (e ExportadorTexto) Exportar(contenido string) string {
    return "TEXTO: " + contenido
}

// Salida esperada:
//   TEXTO: Factura 001
