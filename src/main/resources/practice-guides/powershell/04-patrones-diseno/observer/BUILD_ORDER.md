# Observer mediante scriptblocks — PowerShell

## Concepto

Un script puede registrar bloques de código y ejecutarlos al publicar un mensaje. El dot-sourcing incorpora las funciones al ámbito del script cliente. El arreglo de handlers se mantiene en el ámbito script; no son suscripciones de eventos del sistema operativo.

## Bottom-up

1. `Eventos.ps1` — Inicializar handlers y definir Registrar-Observador y Publicar-Evento.
2. `main.ps1` — Cargar funciones mediante dot-sourcing, registrar un bloque y publicar.

## Top-down

1. `main.ps1` — Bosquejar la publicación y el callback.
2. `Eventos.ps1` — Implementar las funciones requeridas.
3. `main.ps1` — Completar la carga mediante PSScriptRoot y el cliente.

El bosquejo inicial puede no ejecutarse o compilar hasta completar sus colaboradores.

## Híbrido

1. Definir registro y publicación.
2. Cargar el auxiliar y registrar el bloque que imprime.
3. Publicar Factura 001.

## Comprobación

Desde una copia, con PowerShell 7+: `pwsh -NoProfile -File ./main.ps1`. Es ejecución de scripts, no compilación.

Salida esperada:

```text
Evento: Factura 001
```

Trabaja en una copia de los archivos de referencia. Esta guía se consulta, no se mecanografía.
