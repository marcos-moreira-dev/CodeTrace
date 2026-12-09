# Template Method — Java 21

## Concepto

ejecutar es final y fija validación, encabezado, detalle y pie. Las subclases especializan pasos por herencia. El CSV solo admite títulos simples; no es un escritor CSV completo.

## Bottom-up

1. `ProcesoReporte.java` — Definir ejecutar, pasos abstractos y pie.
2. `ReporteTexto.java` — Implementar formato de texto.
3. `ReporteCsv.java` — Implementar CSV y rechazo de caracteres especiales.
4. `MainTemplateMethod.java` — Comprobar ventas,15 e inventario,8; imprimir ambos reportes.

## Top-down

1. `MainTemplateMethod.java` — Bosquejar el uso y resultado: Comprobar ventas,15 e inventario,8; imprimir ambos reportes.
2. `ReporteCsv.java` — Implementar CSV y rechazo de caracteres especiales.
3. `ReporteTexto.java` — Implementar formato de texto.
4. `ProcesoReporte.java` — Definir ejecutar, pasos abstractos y pie.
5. `MainTemplateMethod.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ProcesoReporte.java ReporteTexto.java ReporteCsv.java MainTemplateMethod.java
java -cp out codetrace.practica.patrones.templatemethod.MainTemplateMethod
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
== ventas ==
Total: 15
titulo,total
ventas,15
(una línea en blanco adicional)
```

## Reto

Probar título con coma en una copia; contrastar con Strategy.

Esta guía se consulta, no se mecanografía.
