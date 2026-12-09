# Editor gráfico

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. El programa principal está en un solo archivo: las secuencias describen etapas internas, no nuevas clases.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Trabaja siempre en una copia.

## Bottom-up

1. `DrawingApp.java` — Crear Canvas, obtener GraphicsContext e implementar clear.
2. `DrawingApp.java` — Dibujar figuras iniciales y conectar eventos de ratón.
3. `DrawingApp.java` — Incorporar ColorPicker, Clear y ensamblar la ventana.

## Top-down

1. `DrawingApp.java` — Bosquejar lienzo, controles y estado.
2. `DrawingApp.java` — Definir clear y el trazado mediante eventos.
3. `DrawingApp.java` — Completar figuras iniciales y ensamblaje.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Mostrar el lienzo y las figuras iniciales.
2. Conectar mousePressed y mouseDragged para trazar.
3. Cambiar color para el siguiente trazo y comprobar Clear.

## Comprobación

Arrastrar el puntero sobre el lienzo; comprobar las coordenadas en la barra de estado. Clear pinta el lienzo de blanco.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.drawing.DrawingApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Resultado visual de la aplicación real

![Captura Windows de drawing](../../../../../screenshots/07-drawing.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
