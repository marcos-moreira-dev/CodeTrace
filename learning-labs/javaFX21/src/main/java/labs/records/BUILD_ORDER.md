# Gestor de registros

## Objetivo y preparación

Consulta DOMINIO.md en la carpeta de estudio de CodeTrace. Reconstruye los archivos según sus responsabilidades.

El CSS y el pom.xml son compartidos. En la vista de estudio copia la configuración, classic.css y _soporte/PreviewCapture.java. PreviewCapture.java es una utilidad de captura, no es necesario mecanografiarla, pero la clase principal la invoca y se necesita para compilar la referencia original sin cambios. Trabaja siempre en una copia.

## Bottom-up

1. `Product.java` — Definir nombre y cantidad de stock.
2. `RecordsApp.java` — Presentar tabla, formulario y operaciones en memoria.

## Top-down

1. `RecordsApp.java` — Bosquejar tabla, selección y acciones.
2. `Product.java` — Definir los atributos necesarios y validación.
3. `RecordsApp.java` — Completar altas, cambios y bajas.

El boceto inicial puede no compilar; completa los colaboradores antes de la ejecución integral.

## Híbrido

1. Mostrar los productos iniciales.
2. Conectar selección y formulario; implementar Add y Update.
3. Añadir Delete y comprobar entradas inválidas.

## Comprobación

Agregar un producto, seleccionarlo, cambiar su cantidad y eliminarlo. Rechazar nombres inválidos o cantidades negativas; los datos se pierden al cerrar.

## Ejecutar (desde javaFX21)

`mvn "-Dmain.class=labs.records.RecordsApp" javafx:run`

En CodeTrace los archivos del proyecto están agrupados en una carpeta de estudio con POM propio. Usa Java 21 y Maven; la primera resolución de dependencias puede requerir Internet.

## Resultado visual de la aplicación real

![Captura Windows de records](../../../../../screenshots/05-records.png)

PNG original de la ejecución validada, no una maqueta. [Galería completa](../../../../../screenshots/README.md).
