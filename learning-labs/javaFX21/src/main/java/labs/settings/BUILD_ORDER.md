# Gestor de configuración
**Arquetipo:** Editar y exportar preferencias. El formulario no cambia el tema de la propia ventana.

Archivos de estudio: AppSettings.java, SettingsApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
SettingsApp.java: bosquejar controles; AppSettings.java; completar guardado.

## Bottom-up
AppSettings.java; SettingsApp.java.

## Híbrido
Formulario; modelo; valores por defecto; exportar propiedades.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.settings.SettingsApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.
