package labs.media;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.scene.paint.Color;
import javafx.stage.*;
import labs.support.PreviewCapture;
import java.io.File;
import java.util.Locale;

public final class MediaApp extends Application {
    // StackPane superpone sus nodos hijos.
    private final StackPane viewer = new StackPane();
    private final Label status = new Label("Sample image");
    private MediaPlayer player;

    // JavaFX invoca start en el hilo de aplicación; Stage representa la ventana.
    @Override
    public void start(Stage stage) {
        Button open = new Button("Open...");
        open.setOnAction(event -> {
            // FileChooser ofrece un diálogo de selección de archivos.
            FileChooser chooser = new FileChooser();
            // ExtensionFilter restringe los tipos que muestra el selector.
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(
                    "Media", "*.png", "*.jpg", "*.jpeg", "*.mp3", "*.mp4", "*.wav"));
            // showOpenDialog retorna el archivo elegido o null al cancelar.
            File file = chooser.showOpenDialog(stage);
            if (file != null) open(file);
        });
        Button play = new Button("Play");
        play.setOnAction(event -> { if (player != null) player.play(); });
        Button pause = new Button("Pause");
        pause.setOnAction(event -> { if (player != null) player.pause(); });
        // setAll sustituye los nodos hijos del contenedor.
        viewer.getChildren().setAll(imageView(sampleImage()));
        status.getStyleClass().add("status");
        // La barra inferior ocupa el ancho disponible del BorderPane.
        status.setMaxWidth(Double.MAX_VALUE);
        // BorderPane distribuye sus nodos entre centro, arriba, derecha, abajo e izquierda.
        var root = new BorderPane(viewer, new ToolBar(open, play, pause), null, status, null);
        // Scene contiene el grafo de nodos y establece el tamaño inicial.
        var scene = new Scene(root, 850, 500);
        // Carga una hoja CSS de JavaFX desde los recursos del proyecto.
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Media Viewer");
        // Asocia la escena con la ventana.
        stage.setScene(scene);
        // show hace visible el Stage.
        stage.show();
        PreviewCapture.afterShow(stage, "06-media");
    }

    private ImageView imageView(Image image) {
        // ImageView representa una imagen como nodo del grafo de escena.
        var view = new ImageView(image);
        // Preserva la relación de aspecto al ajustar el tamaño.
        view.setPreserveRatio(true);
        // bind crea una vinculación unidireccional que actualiza el ancho automáticamente.
        view.fitWidthProperty().bind(viewer.widthProperty().subtract(20));
        view.fitHeightProperty().bind(viewer.heightProperty().subtract(20));
        return view;
    }

    private void open(File file) {
        stop();
        String name = file.getName().toLowerCase(Locale.ROOT);
        try {
            if (name.endsWith(".png") || name.endsWith(".jpg") || name.endsWith(".jpeg")) {
                // Image carga datos de imagen a partir de una URL.
                Image image = new Image(file.toURI().toString());
                if (image.isError()) throw new IllegalArgumentException("Invalid image");
                viewer.getChildren().setAll(imageView(image));
            } else {
                // Media identifica el recurso; MediaPlayer controla su reproducción.
                player = new MediaPlayer(new Media(file.toURI().toString()));
                // MediaView muestra el vídeo del reproductor asociado.
                var view = new MediaView(player);
                view.setPreserveRatio(true);
                view.fitWidthProperty().bind(viewer.widthProperty());
                view.fitHeightProperty().bind(viewer.heightProperty());
                viewer.getChildren().setAll(new Label("Media loaded — press Play"), view);
                // El callback informa errores de reproducción que pueden ocurrir asincrónicamente.
                player.setOnError(() -> status.setText("Unsupported media or playback error"));
            }
            status.setText(file.getName());
        } catch (RuntimeException ex) {
            stop();
            status.setText("Unable to open media");
        }
    }

    // A generated color test image; no external picture is needed for the lesson.
    private Image sampleImage() {
        // WritableImage permite modificar píxeles mediante PixelWriter.
        WritableImage image = new WritableImage(480, 280);
        var pixels = image.getPixelWriter();
        Color[] colors = {Color.LIGHTBLUE, Color.STEELBLUE, Color.DARKSLATEBLUE,
                Color.LIGHTSTEELBLUE, Color.CADETBLUE, Color.DARKSLATEGRAY};
        for (int y = 0; y < 280; y++) {
            for (int x = 0; x < 480; x++) {
                pixels.setColor(x, y, colors[x / 80].interpolate(Color.WHITE, y / 560.0));
            }
        }
        return image;
    }

    @Override
    public void stop() {
        if (player != null) {
            // dispose libera los recursos del reproductor; no equivale a pause.
            player.dispose();
            player = null;
        }
    }

    public static void main(String[] args) {
        // launch inicia el runtime JavaFX y su ciclo de vida.
        launch(args);
    }
}
