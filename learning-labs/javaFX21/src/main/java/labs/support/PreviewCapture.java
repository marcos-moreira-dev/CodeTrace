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

        boolean ventana = "true".equalsIgnoreCase(System.getenv("CODETRACE_CAPTURE_WINDOW"));
        // En X11 el gestor de ventanas confirma la geometría de forma asíncrona.
        // Primero se deja aparecer la ventana; después se establece un tamaño de evidencia.
        if (ventana) {
            var prepare = new PauseTransition(Duration.millis(700));
            prepare.setOnFinished(event -> {
                stage.setMinWidth(850);
                stage.setMinHeight(500);
                stage.setWidth(920);
                stage.setHeight(580);
                stage.centerOnScreen();
                stage.toFront();
            });
            prepare.play();
        }
        // Let JavaFX render and lay out the actual scene before saving its pixels.
        // PauseTransition programa una acción posterior sin bloquear el hilo gráfico.
        PauseTransition delay = new PauseTransition(Duration.seconds(ventana ? 3 : 2));
        // El manejador se ejecuta al finalizar la transición.
        delay.setOnFinished(event -> {
            try {
                Path output = Path.of(folder).resolve(name + ".png");
                Files.createDirectories(output.getParent());
                // snapshot captura los píxeles del grafo de escena.
                java.awt.image.BufferedImage image;
                if (ventana) {
                    // Robot captura el escritorio real, incluyendo la decoración del gestor de ventanas.
                    int x = (int) Math.floor(stage.getX());
                    int y = (int) Math.floor(stage.getY());
                    int width = (int) Math.ceil(stage.getWidth());
                    int height = (int) Math.ceil(stage.getHeight());
                    if (width < 850 || height < 500)
                        throw new IllegalStateException("Native window too small: " + width + "x" + height);
                    if (width <= stage.getScene().getWidth() || height <= stage.getScene().getHeight())
                        throw new IllegalStateException("Window manager decoration unavailable");
                    var robot = new javafx.scene.robot.Robot();
                    image = SwingFXUtils.fromFXImage(
                            robot.getScreenCapture(null, x, y, width, height, false), null);
                } else {
                    // La captura de escena sigue disponible para diagnósticos sin gestor de ventanas.
                    image = SwingFXUtils.fromFXImage(stage.getScene().snapshot(null), null);
                }
                if (!ImageIO.write(image, "png", output.toFile())) {
                    throw new IllegalStateException("PNG writer unavailable");
                }
                System.out.println("CAPTURE: " + output + " (" + image.getWidth() + "x" + image.getHeight() + ")");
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
