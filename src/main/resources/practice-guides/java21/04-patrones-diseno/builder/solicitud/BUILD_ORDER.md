# Builder — Java 21

## Concepto

El record Solicitud contiene ruta, método y una copia no modificable de cabeceras. Builder acumula datos y valida ruta y método al construir. El constructor directo del record solo exige ruta y método no nulos, no todas las reglas del builder. No realiza HTTP.

## Bottom-up

1. `Solicitud.java` — Definir record, constructor compacto y clase Builder interna con métodos fluidos.
2. `MainBuilder.java` — Construir POST /facturas con una cabecera.

## Top-down

1. `MainBuilder.java` — Bosquejar el uso y resultado: Construir POST /facturas con una cabecera.
2. `Solicitud.java` — Definir record, constructor compacto y clase Builder interna con métodos fluidos.
3. `MainBuilder.java` — Completar el cliente y comprobar.

Los bocetos pueden no compilar hasta completar todos los contratos y clases requeridos. Conserva los tipos internos en su archivo original.

## Híbrido

1. Reconstruir el contrato y un colaborador mínimo.
2. Completar las restantes responsabilidades y comprobar un caso pequeño.
3. Ejecutar el cliente original y contrastar su comportamiento.

## Comprobación

Desde PowerShell en una copia de esta unidad, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out Solicitud.java MainBuilder.java
java -cp out codetrace.practica.patrones.builder.MainBuilder
```

Si falla javac, no ejecutes el cliente.

Resultado esperado:

```text
POST /facturas (1 cabecera)
```

## Reto

Probar una ruta inválida por medio del builder y comprobar que reutilizarlo no modifica el producto previo.

Esta guía se consulta, no se mecanografía.
