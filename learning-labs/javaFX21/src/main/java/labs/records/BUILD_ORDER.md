# Gestor de registros
**Arquetipo:** Editar entidades simples en memoria.

Archivos de estudio: Product.java, RecordsApp.java. El CSS y el pom.xml son compartidos. PreviewCapture.java es una utilidad de pruebas, no es necesario escribirla para practicar el arquetipo.

## Top-down
RecordsApp.java: bosquejar tabla; Product.java; completar App.

## Bottom-up
Product.java; RecordsApp.java.

## Híbrido
Tabla fija; alta; modificación; eliminación; validación.

## Ejecutar (desde javaFX21)
`mvn "-Dmain.class=labs.records.RecordsApp" javafx:run`

Escribe el código a mano, prueba cada cambio y compara con la captura real cuando se haya generado. No memorices el orden; dedúcelo de las responsabilidades.
