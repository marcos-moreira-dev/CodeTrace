# Inspector de archivos
Top-down: InspectorApp → FileRepository (contrato de lectura) → FileInfo → completar repositorio y App.
Bottom-up: FileInfo → FileRepository → InspectorApp.
Híbrido: Ventana vacía → FileInfo → lectura en Task → árbol y propiedades → errores.
Preparación común: revisar pom.xml y classic.css. Comprobar desde javaFX21: `mvn test`. Abrir con `mvn "-Dmain.class=labs.inspector.InspectorApp" javafx:run`. Cierra la ventana al finalizar. Revisa que los controles reaccionen; la prueba unitaria no certifica la apariencia.
