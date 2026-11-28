// CodeTrace | Referencia: Go 1.24.
// Ejecutar: go run Pila.go
// Comandos desde la carpeta del ejercicio, en una copia.

package main
import "fmt"
// Pila LIFO: el extremo final del slice representa la cima.
type Pila struct { datos []int }
// Agrega en la cima; el orden de extracción es inverso al de llegada.
func (p *Pila) Apilar(valor int) { p.datos = append(p.datos, valor) }
// Retira el último elemento; el booleano distingue una pila vacía de un valor cero.
func (p *Pila) Desapilar() (int, bool) {
    if len(p.datos) == 0 { return 0, false }
    ultimo := len(p.datos) - 1
    valor := p.datos[ultimo]
    p.datos = p.datos[:ultimo]
    return valor, true
}
// Demuestra que el último elemento apilado es el primero que sale.
func main() {
    pila := &Pila{}
    pila.Apilar(12)
    pila.Apilar(8)
    valor, ok := pila.Desapilar()
    if ok { fmt.Println(valor) }
}

// Salida esperada:
//   8
