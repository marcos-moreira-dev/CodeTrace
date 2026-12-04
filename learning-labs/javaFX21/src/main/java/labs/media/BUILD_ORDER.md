# Visor multimedia
**Arquetipo:** Visualizar imágenes y reproducir medios locales compatibles.

Archivos de estudio: MediaApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
Dentro de MediaApp: ventana, botones, métodos de carga y cierre.

## Bottom-up
Dentro de MediaApp: generar imagen, construir vista, cargar medios, ensamblar ventana.

## Híbrido
Imagen de prueba; abrir imágenes; abrir audio/vídeo; reproducción y liberación.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.media.MediaApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.

## Resultado visual de la aplicación real

![Captura Windows de media](../../../../../screenshots/06-media.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
