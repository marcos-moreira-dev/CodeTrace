# Factory Method — Java 21

## Concepto y papel en el integrador

CreadorReporte fija publicar y delega crearExportador a las subclases. Los productos devuelven texto, incluido un formato CSV simplificado; no escriben archivos.

Este patrón aporta colaboradores a la partida principal. El Main local es una demostración independiente, no es invocado por la fachada.

## Bottom-up

1. `ExportadorResultado.java` — Declarar exportar.
2. `ExportadorTexto.java` — Implementar texto.
3. `ExportadorCsv.java` — Implementar representación CSV.
4. `CreadorReporte.java` — Definir flujo publicar y método de creación.
5. `CreadorTexto.java` — Crear exportador de texto.
6. `CreadorCsv.java` — Crear exportador CSV.
7. `MainFactoryMethodCS.java` — Comparar ambos formatos con siete puntos.

## Top-down

1. `MainFactoryMethodCS.java` — Bosquejar el resultado: Comparar ambos formatos con siete puntos.
2. `CreadorCsv.java` — Crear exportador CSV.
3. `CreadorTexto.java` — Crear exportador de texto.
4. `CreadorReporte.java` — Definir flujo publicar y método de creación.
5. `ExportadorCsv.java` — Implementar representación CSV.
6. `ExportadorTexto.java` — Implementar texto.
7. `ExportadorResultado.java` — Declarar exportar.
8. `MainFactoryMethodCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ExportadorResultado.java ExportadorTexto.java ExportadorCsv.java CreadorReporte.java CreadorTexto.java CreadorCsv.java MainFactoryMethodCS.java
java -cp out codetrace.practica.counterstrike.factorymethod.MainFactoryMethodCS
```

Resultado esperado:

```text
Texto: CT=7
CSV: equipo,rondas;CT,7
```

## Reto

Añadir otro formato sin cambiar publicar.

Esta guía se consulta, no se mecanografía.
