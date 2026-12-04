# Workspace técnico
**Arquetipo:** Coordinar documentos abiertos y navegación.

Archivos de estudio: Document.java, WorkspaceModel.java, WorkspaceApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
WorkspaceApp.java: bosquejar sidebar y pestañas; Document.java; WorkspaceModel.java; completar App.

## Bottom-up
Document.java; WorkspaceModel.java; WorkspaceApp.java.

## Híbrido
Ventana vacía; documentos de ejemplo; abrir pestañas; evitar duplicados.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.workspace.WorkspaceApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.

## Anatomía visual

![Anatomía del workspace](../../../../../../diagramas/workspace-anatomia.svg)

El diagrama explica la composición de contenedores, no sustituye la captura real.

## Resultado visual de la aplicación real

![Captura Windows de workspace](../../../../../screenshots/02-workspace.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
