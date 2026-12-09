# Recursos y excepciones suprimidas — Java 21

## Concepto

RecursoDemostrativo implementa AutoCloseable y falla deliberadamente al procesar y cerrar. El fallo del cuerpo queda como principal, el de cierre se conserva en getSuppressed.

## Bottom-up

1. `RecursoDemostrativo.java`: definir constructor, procesar y close.
2. `MainRecursosYSuppressed.java`: gestionar el recurso y verificar ambas excepciones.

## Top-down

1. `MainRecursosYSuppressed.java`: bosquejar try-with-resources y diagnóstico esperado.
2. `RecursoDemostrativo.java`: definir contrato y fallos simulados.
3. `MainRecursosYSuppressed.java`: completar comprobaciones.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out RecursoDemostrativo.java MainRecursosYSuppressed.java
java -cp out MainRecursosYSuppressed
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
Abrir: demostración
Cerrar: demostración
Principal: Error del proceso demostración
Suprimidas: 1
```

## Reto

El cliente verifica además el mensaje de cierre; no lo imprime.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Flujo del ejemplo](cierre.svg)
