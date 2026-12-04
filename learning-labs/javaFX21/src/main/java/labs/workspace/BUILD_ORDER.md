# Workspace técnico
Top-down: WorkspaceApp → WorkspaceModel → Document → completar App.
Bottom-up: Document → WorkspaceModel → WorkspaceApp.
Híbrido: Shell → documentos ficticios → pestañas → impedir duplicados → estado.
Preparación común: revisar pom.xml y classic.css. Comprobar desde javaFX21: `mvn test`. Abrir con `mvn "-Dmain.class=labs.workspace.WorkspaceApp" javafx:run`. Cierra la ventana al finalizar. Revisa que los controles reaccionen; la prueba unitaria no certifica la apariencia.
