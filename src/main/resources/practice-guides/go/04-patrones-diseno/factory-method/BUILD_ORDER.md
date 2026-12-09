# Factory Method mediante interfaces — Go

## Concepto

Una fábrica crea un objeto que cumple un contrato de exportación. El cliente utiliza Fabrica y Exportador sin necesitar el algoritmo de formato concreto. Go satisface interfaces implícitamente; no se requieren jerarquías de clases ni archivos externos.

## Bottom-up

1. `exportador.go` — Definir Exportador y ExportadorTexto.
2. `fabrica.go` — Definir Fabrica y FabricaTexto.
3. `main.go` — Usar la fábrica y exportar el texto.

## Top-down

1. `main.go` — Bosquejar la creación y exportación.
2. `fabrica.go` — Definir el contrato de creación.
3. `exportador.go` — Definir y concretar el producto devuelto.
4. `fabrica.go` — Completar Crear.
5. `main.go` — Completar el cliente.

El bosquejo inicial puede no ejecutarse o compilar hasta completar sus colaboradores.

## Híbrido

1. Probar el exportador concreto.
2. Añadir la fábrica que devuelve la interfaz.
3. Consumir ambas interfaces desde el cliente.

## Comprobación

En la copia de esta carpeta, con Go 1.23 o posterior según las cabeceras (Go 1.24 como objetivo del paquete), ejecuta `go run exportador.go fabrica.go main.go`. No es necesario declarar un módulo para este comando con archivos explícitos.

Salida esperada:

```text
TEXTO: Factura 001
```

Trabaja en una copia de los archivos de referencia. Esta guía se consulta, no se mecanografía.
