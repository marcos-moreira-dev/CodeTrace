# Explorador de archivos
**Arquetipo:** Navegar contenedores, rutas y listas.

Archivos de estudio: FileEntry.java, ExplorerApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
ExplorerApp.java: bosquejar navegación; FileEntry.java; completar App.

## Bottom-up
FileEntry.java; ExplorerApp.java.

## Híbrido
Listado fijo; listado real; doble clic; subir y errores.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.explorer.ExplorerApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.
