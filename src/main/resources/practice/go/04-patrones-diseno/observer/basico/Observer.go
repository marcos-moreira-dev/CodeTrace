// CodeTrace | Referencia: Go 1.24.
// Ejecutar: go run Observer.go
// Desde la carpeta del ejercicio, en una copia.

package main
import "fmt"
// Contrato funcional de una reacción al cambio publicado.
type Observador func(int)
// Sujeto que mantiene las suscripciones sin conocer sus comportamientos.
type Emisor struct { oyentes []Observador }
// Registra un receptor para futuras notificaciones.
func (e *Emisor) Suscribir(listener Observador) {
    e.oyentes = append(e.oyentes, listener)
}
// Distribuye el dato sincrónicamente a todos los oyentes registrados.
func (e *Emisor) Actualizar(valor int) {
    for _, listener := range e.oyentes { listener(valor) }
}
// Conecta una reacción de consola y publica un cambio de prueba.
func main() {
    e := &Emisor{}
    e.Suscribir(func(v int) { fmt.Println("Cambio:", v) })
    e.Actualizar(42)
}

// Salida esperada:
//   Cambio: 42
