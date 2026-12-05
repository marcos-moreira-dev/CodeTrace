package labs.monitor;

import javafx.application.Application;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import labs.support.PreviewCapture;

public final class MonitorApp extends Application {
    private final SampleGenerator generator = new SampleGenerator();
    // Series agrupa los puntos de datos que dibuja un gráfico XY.
    private final XYChart.Series<Number, Number> series = new XYChart.Series<>();
    private final Label status = new Label("Paused");
    private long tick;
    private Timeline timer;

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        // NumberAxis representa una escala numérica.
        var x = new NumberAxis();
        x.setLabel("Sample");
        // Este constructor fija límite inferior, superior y separación de marcas.
        var y = new NumberAxis(0, 100, 20);
        y.setLabel("Simulated load (%)");
        // LineChart representa series con dos ejes y segmentos entre puntos.
        var chart = new LineChart<Number, Number>(x, y);
        // Desactivar la animación evita transiciones al modificar datos.
        chart.setAnimated(false);
        chart.setCreateSymbols(false);
        series.setName("Synthetic signal");
        // La lista de series del gráfico es observable.
        chart.getData().add(series);

        for (int i = 0; i < 30; i++) addSample();
        // Timeline ejecuta KeyFrames en el hilo JavaFX según su intervalo.
        timer = new Timeline(new KeyFrame(Duration.millis(500), event -> addSample()));
        // INDEFINITE repite la animación hasta que se detenga.
        timer.setCycleCount(Animation.INDEFINITE);
        Button start = new Button("Start");
        start.setOnAction(event -> timer.play());
        Button pause = new Button("Pause");
        pause.setOnAction(event -> {
            timer.pause();
            status.setText("Paused");
        });
        status.getStyleClass().add("status");
        // La barra inferior ocupa el ancho disponible del BorderPane.
        status.setMaxWidth(Double.MAX_VALUE);
        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(chart, new ToolBar(start, pause), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 850, 480);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Technical Monitor (simulation)");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        // show hace visible el Stage.
        stage.show();
        PreviewCapture.afterShow(stage, "04-monitor");
    }

    private void addSample() {
        Sample sample = generator.at(tick++);
        // XYChart.Data representa un par de coordenadas; la lista actualiza el gráfico.
        series.getData().add(new XYChart.Data<>(sample.tick(), sample.utilization()));
        if (series.getData().size() > 60) series.getData().removeFirst();
        status.setText(String.format("Simulated load: %.1f %%", sample.utilization()));
    }

    // stop es el método de ciclo de vida para liberar recursos al cerrar.
    @Override
    public void stop() {
        if (timer != null) timer.stop();
    }

    public static void main(String[] args) {
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
