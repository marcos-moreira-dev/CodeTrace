package labs.drawing;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import labs.support.PreviewCapture;

public final class DrawingApp extends Application {
    private final Canvas canvas = new Canvas(650, 360);
    private final ColorPicker color = new ColorPicker(Color.STEELBLUE);
    private final Label status = new Label("Ready");

    @Override
    public void start(Stage stage) {
        GraphicsContext pen = canvas.getGraphicsContext2D();
        clear();
        pen.setFill(Color.LIGHTSTEELBLUE);
        pen.fillRoundRect(50, 45, 230, 130, 14, 14);
        pen.setFill(Color.STEELBLUE);
        pen.fillOval(320, 75, 120, 120);
        pen.setStroke(Color.DARKSLATEGRAY);
        pen.strokeRect(35, 30, 435, 180);
        canvas.setOnMousePressed(event -> {
            pen.beginPath();
            pen.moveTo(event.getX(), event.getY());
            pen.setStroke(color.getValue());
            pen.setLineWidth(3);
        });
        canvas.setOnMouseDragged(event -> {
            pen.lineTo(event.getX(), event.getY());
            pen.stroke();
            status.setText("Drawing: " + (int) event.getX() + ", " + (int) event.getY());
        });
        Button reset = new Button("Clear");
        reset.setOnAction(event -> clear());
        status.getStyleClass().add("status");
        var root = new BorderPane(new StackPane(canvas), new ToolBar(color, reset), null, status, null);
        var scene = new Scene(root, 850, 500);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Canvas Editor");
        stage.setScene(scene);
        stage.show();
        PreviewCapture.afterShow(stage, "07-drawing");
    }

    private void clear() {
        GraphicsContext pen = canvas.getGraphicsContext2D();
        pen.setFill(Color.WHITE);
        pen.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        status.setText("Canvas cleared");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
