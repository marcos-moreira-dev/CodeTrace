# Workspace técnico

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. Reconstruye los archivos según sus responsabilidades.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Trabaja siempre en una copia.

## Bottom-up

1. `Document.java` — Definir título y contenido.
2. `WorkspaceModel.java` — Proporcionar documentos de ejemplo.
3. `WorkspaceApp.java` — Componer lista, pestañas y barra de estado.

## Top-down

1. `WorkspaceApp.java` — Bosquejar lista y pestañas.
2. `Document.java` — Definir el documento que la vista necesita.
3. `WorkspaceModel.java` — Proporcionar los documentos.
4. `WorkspaceApp.java` — Completar apertura, selección y cierre.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Construir la ventana con SplitPane y TabPane.
2. Cargar los documentos del modelo y abrir una pestaña.
3. Evitar duplicados por título; comprobar selección y Close all.

## Comprobación

Abrir un documento por botón o doble clic; repetir la apertura y observar que se selecciona la pestaña existente. Close all cierra las vistas.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.workspace.WorkspaceApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Anatomía visual

![Anatomía del workspace](../../../../../../diagramas/workspace-anatomia.svg)

Composición de contenedores, no captura.

## Resultado visual de la aplicación real

![Captura Windows de workspace](../../../../../screenshots/02-workspace.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
