package com.mmdev.codetrace.app;

import com.mmdev.codetrace.library.BuiltInLibrary;
import com.mmdev.codetrace.ui.DocumentTabs;
import com.mmdev.codetrace.ui.ReadOnlyMarkdownPane;
import com.mmdev.codetrace.ui.TypingEditor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.nio.file.Files;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javafx.application.Platform;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

@EnabledIfSystemProperty(named = "codetrace.facturadorSmoke", matches = "true")
class FacturadorStudySmokeTest {
    @TempDir Path temp;

    @Test
    void opensIntegratedInvoiceStudyInTheEditor() throws Exception {
        var library = new BuiltInLibrary(temp);
        Path root = library.open(BuiltInLibrary.FACTURADOR);
        CountDownLatch finished = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Platform.startup(() -> Platform.setImplicitExit(false));
        Platform.runLater(() -> {
            Stage stage = new Stage();
            try {
                var app = new CodeTraceApp();
                app.start(stage);
                Method activate = CodeTraceApp.class.getDeclaredMethod("activateReference", Path.class);
                activate.setAccessible(true);
                activate.invoke(app, root);
                Method open = CodeTraceApp.class.getDeclaredMethod("openForPractice", Path.class);
                open.setAccessible(true);
                var tabs = (TabPane) field("tabs").get(app);
                var sessions = (Map<?, ?>) field("sessions").get(app);
                var tree = (com.mmdev.codetrace.ui.ReferenceTree) field("tree").get(app);
                var names = java.util.List.of("01-postgresql/src/01_schema.sql",
                        "02-spring-boot/src/main/java/com/mmdev/facturador/dominio/CalculadoraFactura.java",
                        "03-angular/src/app.html", "03-angular/src/app.css", "03-angular/src/app.ts");
                // Separate opening from capture so JavaFX has a pulse to render the explorer.
                var step = new java.util.concurrent.atomic.AtomicInteger(-2);
                var poll = new javafx.animation.Timeline();
                poll.getKeyFrames().add(new javafx.animation.KeyFrame(javafx.util.Duration.millis(150), event -> {
                    try {
                        if (tree.isBusy() || tree.isIndexing()
                                || field("referenceIndex").get(app) == null
                                || field("catalogue").get(app) == null) return;
                        int i = step.get();
                        if (i == -2) {
                            assertEquals(root, tree.getRoot().getValue());
                            assertFalse(tree.getRoot().getChildren().isEmpty());
                            open.invoke(app, root.resolve("00-dominio/DOMINIO.md"));
                            assertInstanceOf(ReadOnlyMarkdownPane.class, tabs.getSelectionModel().getSelectedItem().getContent());
                            assertTrue(sessions.isEmpty());
                        } else if (i == -1) {
                            open.invoke(app, root.resolve(names.getFirst()));
                        } else {
                            String name = names.get(i);
                            assertInstanceOf(TypingEditor.class, tabs.getSelectionModel().getSelectedItem().getContent());
                            assertTrue(sessions.containsKey(name));
                            capture(stage, "facturador-" + name.substring(name.lastIndexOf('.') + 1) + ".png");
                            if (i + 1 == names.size()) {
                                poll.stop();
                                assertEquals(5, sessions.size());
                                ((DocumentTabs) field("documents").get(app)).closeAll();
                                finish(stage, finished);
                                return;
                            }
                            open.invoke(app, root.resolve(names.get(i+1)));
                        }
                        step.incrementAndGet();
                    } catch (Throwable error) {
                        poll.stop();
                        failure.set(error);
                        finish(stage, finished);
                    }
                }));
                poll.setCycleCount(120);
                poll.setOnFinished(event -> {
                    failure.set(new AssertionError("Reference tree did not finish indexing"));
                    finish(stage, finished);
                });
                poll.play();
            } catch (Throwable error) {
                failure.set(error);
                finish(stage, finished);
            }
        });
        assertTrue(finished.await(30, TimeUnit.SECONDS), "Facturador editor test timed out");
        if (failure.get() != null) fail("Facturador editor integration", failure.get());
    }

    private static void finish(Stage stage, CountDownLatch finished) {
        stage.fireEvent(new javafx.stage.WindowEvent(stage, javafx.stage.WindowEvent.WINDOW_CLOSE_REQUEST));
        stage.hide();
        var drain = new javafx.animation.PauseTransition(javafx.util.Duration.millis(1000));
        drain.setOnFinished(event -> {
            finished.countDown();
            Platform.exit();
        });
        drain.play();
    }

    /** Evidence from a synthetic CI project only; never captures the host desktop. */
    private static void capture(Stage stage, String name) throws Exception {
        var scene = stage.getScene();
        scene.getRoot().applyCss();
        scene.getRoot().layout();
        var image = scene.snapshot(null);
        int width = (int) image.getWidth();
        int height = (int) image.getHeight();
        var png = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        int[] pixels = new int[width * height];
        image.getPixelReader().getPixels(0, 0, width, height,
                javafx.scene.image.PixelFormat.getIntArgbInstance(), pixels, 0, width);
        png.setRGB(0, 0, width, height, pixels, 0, width);
        Path folder = Files.createDirectories(Path.of("target", "qa-study"));
        assertTrue(ImageIO.write(png, "png", folder.resolve(name).toFile()));
    }

    private static Field field(String name) throws Exception {
        Field field = CodeTraceApp.class.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }
}
