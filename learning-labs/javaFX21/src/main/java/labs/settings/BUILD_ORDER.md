# Gestor de configuración

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. Reconstruye los archivos según sus responsabilidades.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Trabaja siempre en una copia.

## Bottom-up

1. `AppSettings.java` — Representar tema, visibilidad de estado y tamaño de fuente.
2. `SettingsApp.java` — Construir controles, restaurar valores y exportar Properties.

## Top-down

1. `SettingsApp.java` — Bosquejar formulario y acciones.
2. `AppSettings.java` — Definir los valores que se guardarán.
3. `SettingsApp.java` — Completar restauración y escritura del archivo.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Construir formulario con Classic, 12 y barra de estado seleccionada.
2. Modificar opciones y comprobar Restore defaults.
3. Exportar settings.properties y comprobar las tres claves.

## Comprobación

Save as exporta theme, showStatus y fontSize; Restore defaults restablece Classic, true y 12. No aplica el tema ni importa configuraciones.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.settings.SettingsApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Resultado visual de la aplicación real

![Captura Windows de settings](../../../../../screenshots/08-settings.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
