package labs.support;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.embed.swing.SwingFXUtils;
import javafx.stage.Stage;
import javafx.util.Duration;
import javax.imageio.ImageIO;
import java.nio.file.Files;
import java.nio.file.Path;

/** Test utility only; applications work normally without this environment variable. */
public final class PreviewCapture {
    private PreviewCapture() {}

    public static void afterShow(Stage stage, String name) {
        String folder = System.getenv("CODETRACE_CAPTURE_DIR");
        if (folder == null || folder.isBlank()) return;

        // Let JavaFX render and lay out the actual scene before saving its pixels.
        // PauseTransition programa una acción posterior sin bloquear el hilo gráfico.
        PauseTransition delay = new PauseTransition(Duration.seconds(2));
        // El manejador se ejecuta al finalizar la transición.
        delay.setOnFinished(event -> {
            try {
                Path output = Path.of(folder).resolve(name + ".png");
                Files.createDirectories(output.getParent());
                // snapshot captura los píxeles del grafo de escena.
                var image = stage.getScene().snapshot(null);
                // SwingFXUtils convierte una imagen JavaFX en BufferedImage.
                if (!ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", output.toFile())) {
                    throw new IllegalStateException("PNG writer unavailable");
                }
                System.out.println("CAPTURE: " + output);
            } catch (Exception ex) {
                ex.printStackTrace();
            } finally {
                // Platform.exit solicita terminar el runtime de JavaFX.
                Platform.exit();
            }
        });
        delay.play();
    }
}
