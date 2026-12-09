# Template Method — Java 21

## Concepto y papel en el integrador

generar es final y fija encabezado y detalle. Las subclases especializan pasos por herencia. El ejemplo no valida datos ni escribe CSV real.

Esta demostración es adicional: no interviene directamente en la partida principal.

## Bottom-up

1. `ProcesoReporte.java` — Definir generar y los pasos abstractos.
2. `ReporteTexto.java` — Implementar formato de texto.
3. `ReporteCsv.java` — Implementar representación CSV.
4. `MainTemplateCS.java` — Generar reportes del mismo mapa y siete puntos.

## Top-down

1. `MainTemplateCS.java` — Bosquejar el resultado: Generar reportes del mismo mapa y siete puntos.
2. `ReporteCsv.java` — Implementar representación CSV.
3. `ReporteTexto.java` — Implementar formato de texto.
4. `ProcesoReporte.java` — Definir generar y los pasos abstractos.
5. `MainTemplateCS.java` — Completar el cliente y verificar.

Los bocetos pueden no compilar hasta completar los contratos y clases requeridos.

## Híbrido y comprobación

Reconstruir primero el contrato y un caso pequeño; después completar la demostración. Desde PowerShell en una copia de esta subcarpeta con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ProcesoReporte.java ReporteTexto.java ReporteCsv.java MainTemplateCS.java
java -cp out codetrace.practica.counterstrike.template.MainTemplateCS
```

Resultado esperado:

```text
Texto: Partida de_dust2: CT=7
CSV: mapa,rondasCt;de_dust2,7
```

## Reto

Contrastar con Strategy y con Factory Method.

Esta guía se consulta, no se mecanografía.
