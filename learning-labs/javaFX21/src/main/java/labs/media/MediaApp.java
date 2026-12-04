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
    private final StackPane viewer = new StackPane();
    private final Label status = new Label("Sample image");
    private MediaPlayer player;

    @Override
    public void start(Stage stage) {
        Button open = new Button("Open...");
        open.setOnAction(event -> {
            FileChooser chooser = new FileChooser();
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter(
                    "Media", "*.png", "*.jpg", "*.jpeg", "*.mp3", "*.mp4", "*.wav"));
            File file = chooser.showOpenDialog(stage);
            if (file != null) open(file);
        });
        Button play = new Button("Play");
        play.setOnAction(event -> { if (player != null) player.play(); });
        Button pause = new Button("Pause");
        pause.setOnAction(event -> { if (player != null) player.pause(); });
        viewer.getChildren().setAll(imageView(sampleImage()));
        status.getStyleClass().add("status");
        var root = new BorderPane(viewer, new ToolBar(open, play, pause), null, status, null);
        var scene = new Scene(root, 850, 500);
        scene.getStylesheets().add(getClass().getResource("/classic.css").toExternalForm());
        stage.setTitle("Media Viewer");
        stage.setScene(scene);
        stage.show();
        PreviewCapture.afterShow(stage, "06-media");
    }

    private ImageView imageView(Image image) {
        var view = new ImageView(image);
        view.setPreserveRatio(true);
        view.fitWidthProperty().bind(viewer.widthProperty().subtract(20));
        view.fitHeightProperty().bind(viewer.heightProperty().subtract(20));
        return view;
    }

    private void open(File file) {
        stop();
        String name = file.getName().toLowerCase(Locale.ROOT);
        try {
            if (name.endsWith(".png") || name.endsWith(".jpg") || name.endsWith(".jpeg")) {
                Image image = new Image(file.toURI().toString());
                if (image.isError()) throw new IllegalArgumentException("Invalid image");
                viewer.getChildren().setAll(imageView(image));
            } else {
                player = new MediaPlayer(new Media(file.toURI().toString()));
                var view = new MediaView(player);
                view.setPreserveRatio(true);
                view.fitWidthProperty().bind(viewer.widthProperty());
                view.fitHeightProperty().bind(viewer.heightProperty());
                viewer.getChildren().setAll(new Label("Media loaded — press Play"), view);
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
            player.dispose();
            player = null;
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
