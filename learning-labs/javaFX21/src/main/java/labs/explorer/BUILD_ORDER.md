# Explorador de archivos

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. Reconstruye los archivos según sus responsabilidades.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Copia también demo-files para reproducir la demostración inicial. Trabaja siempre en una copia.

## Bottom-up

1. `FileEntry.java` — Representar ruta y si es carpeta.
2. `ExplorerApp.java` — Listar entradas, mostrar ruta y conectar navegación.

## Top-down

1. `ExplorerApp.java` — Bosquejar barra de ruta, botones y lista.
2. `FileEntry.java` — Definir la entrada que necesita la lista.
3. `ExplorerApp.java` — Completar showFolder y eventos de navegación.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Mostrar una lista de entradas de prueba.
2. Leer una carpeta real y actualizar la ruta.
3. Conectar doble clic, Up y Browse; mostrar el mensaje de error cuando no se puede abrir.

## Comprobación

Abrir demo-files, entrar a project con doble clic y regresar con Up. La lista muestra hasta 100 entradas.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.explorer.ExplorerApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Resultado visual de la aplicación real

![Captura Windows de explorer](../../../../../screenshots/03-explorer.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
