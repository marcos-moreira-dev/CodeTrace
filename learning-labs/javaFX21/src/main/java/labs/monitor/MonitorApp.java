package labs.monitor;
import javafx.application.Application;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
public final class MonitorApp extends Application {
    private final SampleGenerator generator=new SampleGenerator();
    private Timeline timer;
    private long tick;
    private final XYChart.Series<Number,Number> series=new XYChart.Series<>();
    @Override public void start(Stage stage) {
        var x=new NumberAxis();
        x.setLabel("Sample");
        var y=new NumberAxis(0,100,20);
        y.setLabel("Simulated load (%)");
        var chart=new LineChart<Number,Number>(x,y);
        chart.setAnimated(false);
        chart.setCreateSymbols(false);
        series.setName("Synthetic signal");
        chart.getData().add(series);
        var status=new Label("Paused");
        status.getStyleClass().add("status");
        timer=new Timeline(new KeyFrame(Duration.millis(500),e-> {
            var sample=generator.at(tick++);
            series.getData().add(new XYChart.Data<>(sample.tick(),sample.utilization()));
            if(series.getData().size()>60)series.getData().remove(0);
            status.setText(String.format("Simulated load: %.1f %%",sample.utilization()));
        }));
        timer.setCycleCount(Animation.INDEFINITE);
        var start=new Button("Start");
        start.setOnAction(e->timer.play());
        var pause=new Button("Pause");
        pause.setOnAction(e-> {
            timer.pause();
            status.setText("Paused");
        });
        var root=new BorderPane(chart,new ToolBar(start,pause),null,status,null);
        var scene=new Scene(root,850,480);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Technical Monitor (simulation)");
        stage.setScene(scene);
        stage.show();
    }
    @Override public void stop() {
        if(timer!=null)timer.stop();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
