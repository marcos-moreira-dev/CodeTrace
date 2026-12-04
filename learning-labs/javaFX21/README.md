# JavaFX 21 — arquetipos
Tres herramientas independientes dentro de un proyecto Maven para compartir dependencias y CSS, no clases de negocio. Cada paquete tiene BUILD_ORDER.md. Usa el JDK 21. Ejecuta `mvn test` y luego uno de estos comandos:
- `mvn "-Dmain.class=labs.inspector.InspectorApp" javafx:run`
- `mvn "-Dmain.class=labs.workspace.WorkspaceApp" javafx:run`
- `mvn "-Dmain.class=labs.monitor.MonitorApp" javafx:run`
Estética inspirada en escritorio clásico, sin copiar recursos de Windows. Inspector de solo lectura (máximo 500 entradas); workspace con documentos ficticios; monitor con señal sintética, no telemetría real. No se han capturado pantallas reales.
