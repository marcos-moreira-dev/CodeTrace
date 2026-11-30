// CodeTrace | Referencia: Go 1.24
// Ejecutar: go run heap_minimo.go
// Desde la carpeta del ejercicio, en una copia.

package main
import (
    "container/heap"
    "fmt"
)

/*
Cliente de heap.Interface de la biblioteca estándar Go.

El contrato exige Len, Less, Swap, Push y Pop. heap.Push y
heap.Pop construyen la disciplina de prioridad usando el tipo
de usuario. Ambos cuestan O(log n), Peek O(1).
*/
type Prioridades []int
// Expone la cantidad de elementos que administra el montículo.
func (p Prioridades) Len() int { return len(p) }
// Define el orden de prioridad: un valor menor precede a otro mayor.
func (p Prioridades) Less(i, j int) bool { return p[i] < p[j] }
// Permite que la biblioteca restaure el invariante permutando dos posiciones.
func (p Prioridades) Swap(i, j int) { p[i], p[j] = p[j], p[i] }
// Agrega una hoja al almacenamiento; heap.Push se encarga de recolocarla.
func (p *Prioridades) Push(x any) { *p = append(*p, x.(int)) }
// Retira la última posición después de que heap.Pop trasladó allí la raíz.
func (p *Prioridades) Pop() any {
    ultimo := len(*p)-1
    x := (*p)[ultimo]
    *p = (*p)[:ultimo]
    return x
}
// Comprueba la extracción de prioridades de menor a mayor.
func main() {
    q := &Prioridades{}
    heap.Init(q)
    for _, x := range []int{7, 1, 5, 2} { heap.Push(q, x) }
    for q.Len() > 0 { fmt.Println(heap.Pop(q)) }
}

// Salida esperada:
//   1
//   2
//   5
//   7
