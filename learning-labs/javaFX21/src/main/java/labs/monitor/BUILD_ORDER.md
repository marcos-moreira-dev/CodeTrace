# Monitor técnico

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. Reconstruye los archivos según sus responsabilidades.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Trabaja siempre en una copia.

## Bottom-up

1. `Sample.java` — Definir índice y valor de una muestra.
2. `SampleGenerator.java` — Calcular la señal sintética.
3. `MonitorApp.java` — Mostrar la serie, gestionar Timeline y acotar el historial.

## Top-down

1. `MonitorApp.java` — Bosquejar ejes, serie y controles.
2. `Sample.java` — Definir los pares de datos del gráfico.
3. `SampleGenerator.java` — Implementar la fuente sintética.
4. `MonitorApp.java` — Completar temporizador, pausa y liberación.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Mostrar muestras fijas en LineChart.
2. Generar 30 muestras iniciales mediante el modelo.
3. Conectar Start y Pause; verificar el límite de 60 muestras y detener el temporizador al cerrar.

## Comprobación

La aplicación inicia pausada con 30 muestras; Start añade puntos cada 500 ms nominales y Pause detiene la actualización. El historial nunca supera 60 puntos.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.monitor.MonitorApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Resultado visual de la aplicación real

![Captura Windows de monitor](../../../../../screenshots/04-monitor.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
