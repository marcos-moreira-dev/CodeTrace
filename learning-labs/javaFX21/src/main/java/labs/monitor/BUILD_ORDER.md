# Monitor técnico
**Arquetipo:** Representar una señal periódica. Los datos son sintéticos, no procesos reales.

Archivos de estudio: Sample.java, SampleGenerator.java, MonitorApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
MonitorApp.java: bosquejar gráfico; Sample.java; SampleGenerator.java; completar App.

## Bottom-up
Sample.java; SampleGenerator.java; MonitorApp.java.

## Híbrido
Gráfico vacío; muestras fijas; temporizador; pausa y cierre.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.monitor.MonitorApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.

## Resultado visual de la aplicación real

![Captura Windows de monitor](../../../../../screenshots/04-monitor.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
