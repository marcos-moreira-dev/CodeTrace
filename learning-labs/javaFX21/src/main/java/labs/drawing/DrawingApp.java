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
    // Canvas es una superficie de dibujo mediante comandos, no un conjunto de nodos por figura.
    private final Canvas canvas = new Canvas(650, 360);
    // ColorPicker proporciona una propiedad observable de color seleccionado.
    private final ColorPicker color = new ColorPicker(Color.STEELBLUE);
    private final Label status = new Label("Ready");

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        // GraphicsContext permite dibujar sobre el Canvas.
        GraphicsContext pen = canvas.getGraphicsContext2D();
        clear();
        pen.setFill(Color.LIGHTSTEELBLUE);
        pen.fillRoundRect(50, 45, 230, 130, 14, 14);
        pen.setFill(Color.STEELBLUE);
        pen.fillOval(320, 75, 120, 120);
        // setStroke configura la pintura de los trazos siguientes.
        pen.setStroke(Color.DARKSLATEGRAY);
        pen.strokeRect(35, 30, 435, 180);
        status.setText("Ready");
        // MouseEvent proporciona las coordenadas locales al iniciar el gesto.
        canvas.setOnMousePressed(event -> {
            pen.beginPath();
            pen.moveTo(event.getX(), event.getY());
            pen.setStroke(color.getValue());
            pen.setLineWidth(3);
        });
        // El evento de arrastre permite actualizar el dibujo durante el movimiento.
        canvas.setOnMouseDragged(event -> {
            pen.lineTo(event.getX(), event.getY());
            pen.stroke();
            status.setText("Drawing: " + (int) event.getX() + ", " + (int) event.getY());
        });
        Button reset = new Button("Clear");
        reset.setOnAction(event -> clear());
        status.getStyleClass().add("status");
        // BorderPane puede ampliar el nodo inferior; Label debe admitir ese ancho.
        status.setMaxWidth(Double.MAX_VALUE);
        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(new StackPane(canvas), new ToolBar(color, reset), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 850, 500);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Canvas Editor");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        // show hace visible el Stage.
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
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
