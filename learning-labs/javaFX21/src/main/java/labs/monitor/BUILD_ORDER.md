# Monitor simulado
Top-down: MonitorApp → SampleGenerator → Sample → completar App.
Bottom-up: Sample → SampleGenerator → MonitorApp.
Híbrido: Gráfico vacío → datos simulados → Timeline → límite de muestras → stop.
Preparación común: revisar pom.xml y classic.css. Comprobar desde javaFX21: `mvn test`. Abrir con `mvn "-Dmain.class=labs.monitor.MonitorApp" javafx:run`. Cierra la ventana al finalizar. Revisa que los controles reaccionen; la prueba unitaria no certifica la apariencia.
