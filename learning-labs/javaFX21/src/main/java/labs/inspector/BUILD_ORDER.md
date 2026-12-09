# Inspector de archivos

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. Reconstruye los archivos según sus responsabilidades.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Copia también demo-files para reproducir la demostración inicial. Trabaja siempre en una copia.

## Bottom-up

1. `FileInfo.java` — Representar ruta, tamaño y tipo.
2. `FileRepository.java` — Leer metadatos de las entradas de una carpeta.
3. `InspectorApp.java` — Construir TreeView, panel de propiedades y carga asíncrona.

## Top-down

1. `InspectorApp.java` — Bosquejar selección, árbol y panel de propiedades.
2. `FileInfo.java` — Definir la información que presenta la interfaz.
3. `FileRepository.java` — Resolver la lectura local.
4. `InspectorApp.java` — Conectar Task, manejadores y control de revisiones.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Construir una ventana con árbol y panel de detalle.
2. Presentar entradas de prueba y sus propiedades.
3. Conectar la lectura local mediante Task; comprobar el cambio de carpeta y el manejo de fallos.

## Comprobación

Abrir demo-files; seleccionar una entrada y comprobar nombre, tipo y tamaño. El listado no recorre descendientes y tiene un máximo de 500 entradas.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.inspector.InspectorApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Flujo de información

![Flujo del inspector](../../../../../../diagramas/inspector-flujo.svg)

Distingue la lectura fuera del hilo JavaFX de la actualización visual.

## Resultado visual de la aplicación real

![Captura Windows de inspector](../../../../../screenshots/01-inspector.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
