# Editor gráfico
**Arquetipo:** Dibujar en un lienzo mediante el ratón.

Archivos de estudio: DrawingApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
Dentro de DrawingApp: bosquejar interfaz, controles y eventos; implementar clear.

## Bottom-up
Dentro de DrawingApp: lienzo, clear, trazado, ensamblar ventana.

## Híbrido
Lienzo y figuras; trazado; selector de color; limpiar.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.drawing.DrawingApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.

## Resultado visual de la aplicación real

![Captura Windows de drawing](../../../../../screenshots/07-drawing.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
