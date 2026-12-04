# Inspector de objetos
**Arquetipo:** Examinar propiedades de una selección. El ejemplo lee archivos.

Archivos de estudio: FileInfo.java, FileRepository.java, InspectorApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
InspectorApp.java: bosquejar la ventana; FileInfo.java; FileRepository.java; completar InspectorApp.java.

## Bottom-up
FileInfo.java; FileRepository.java; InspectorApp.java.

## Híbrido
Árbol vacío; modelo; listado local; selección y propiedades; lectura Task.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.inspector.InspectorApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.

## Flujo de información

![Flujo del inspector](../../../../../../diagramas/inspector-flujo.svg)

Distingue la lectura de archivos en segundo plano de la selección visual y sus propiedades.

## Resultado visual de la aplicación real

![Captura Windows de inspector](../../../../../screenshots/01-inspector.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
