# Visor multimedia

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. El programa principal está en un solo archivo: las secuencias describen etapas internas, no nuevas clases.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Trabaja siempre en una copia.

## Bottom-up

1. `MediaApp.java` — Implementar sampleImage e imageView para la presentación de imágenes.
2. `MediaApp.java` — Implementar open y stop para cargar y liberar recursos.
3. `MediaApp.java` — Ensamblar controles y ventana en start.

## Top-down

1. `MediaApp.java` — Bosquejar el visor, Open, Play y Pause.
2. `MediaApp.java` — Definir imageView, sampleImage, open y stop.
3. `MediaApp.java` — Completar carga de imágenes, MediaPlayer, MediaView y manejo de errores.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Mostrar la imagen sintética inicial.
2. Cargar una imagen local y preservar su proporción.
3. Cargar un medio compatible; probar Play, Pause y liberación del reproductor al cambiar el recurso.

## Comprobación

La imagen inicial es generada por el programa. Abrir una imagen local; probar reproducción de un medio compatible. El filtro de extensiones no garantiza compatibilidad de códecs.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.media.MediaApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Resultado visual de la aplicación real

![Captura Windows de media](../../../../../screenshots/06-media.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
