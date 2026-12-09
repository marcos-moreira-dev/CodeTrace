# Concurrencia con hilos virtuales — Java 21

## Concepto

ExecutorService recibe tareas; Future.get espera resultados y puede propagar fallos. Los hilos virtuales no garantizan paralelismo de CPU ni aceleración. try-with-resources cierra el ejecutor.

## Bottom-up

1. `ConcurrenciaVirtual.java`: crear ejecutor en try-with-resources.
2. Enviar las dos lambdas y conservar sus Future tipados.
3. Obtener e imprimir resultados en orden.

## Top-down

1. Bosquejar los resultados 42 y tarea finalizada.
2. En `ConcurrenciaVirtual.java`, deducir tipos Future y completar envío, espera y cierre.

Los bocetos pueden no compilar hasta completar sus colaboradores. No se crean archivos adicionales para separar tipos internos.

## Híbrido y comprobación

Reconstruye primero un caso mínimo, completa la unidad y comprueba el ejemplo. En PowerShell, desde una copia de esta carpeta, con JDK 21:

```powershell
javac --release 21 -encoding UTF-8 -d out ConcurrenciaVirtual.java
java -cp out ConcurrenciaVirtual
```

Si falla javac, no ejecutes los clientes.

Resultado esperado:

```text
42
tarea finalizada
```

## Reto

Distinguir el orden de impresión del orden en que terminan las tareas.

Esta guía se consulta, no se mecanografía.

## Diagrama explicativo

![Flujo del ejemplo](tareas.svg)
