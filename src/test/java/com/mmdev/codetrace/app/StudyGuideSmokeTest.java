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
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.concurrent.Worker;
import javafx.scene.control.TabPane;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

@EnabledIfSystemProperty(named = "codetrace.guideSmoke", matches = "true")
class StudyGuideSmokeTest {
    @TempDir Path temp;

    @Test
    void rendersPackagedGuideAndOpensSqlWithoutTypingTheGuide() throws Exception {
        var library = new BuiltInLibrary(temp);
        Path root = library.open(BuiltInLibrary.LEARNING_LABS);
        Path guide = root.resolve("postgresql18/units/06-joins/BUILD_ORDER.md");
        Path sql = root.resolve("postgresql18/units/06-joins/exercise.sql");
        CountDownLatch finished = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Platform.startup(() -> {
            Stage stage = new Stage();
            try {
                var app = new CodeTraceApp();
                app.start(stage);
                Field reference = field("reference");
                reference.set(app, root);
                Method open = CodeTraceApp.class.getDeclaredMethod("openForPractice", Path.class);
                open.setAccessible(true);
                open.invoke(app, guide);
                TabPane tabs = (TabPane) field("tabs").get(app);
                var tab = tabs.getSelectionModel().getSelectedItem();
                assertInstanceOf(ReadOnlyMarkdownPane.class, tab.getContent());
                var reader = (ReadOnlyMarkdownPane) tab.getContent();
                var sessions = (Map<?, ?>) field("sessions").get(app);
                assertTrue(sessions.isEmpty(), "Guide must not create typing slots");
                reader.setFontSettings("Consolas", 21);

                // Wait for the actual background renderer and WebEngine.
                Timeline poll = new Timeline();
                poll.getKeyFrames().add(new KeyFrame(Duration.millis(100), event -> {
                    try {
                        if (!(reader.getCenter() instanceof WebView web)
                                || web.getEngine().getLoadWorker().getState() != Worker.State.SUCCEEDED
                                || web.getEngine().getDocument() == null) return;
                        poll.stop();
                        assertFalse(web.getEngine().isJavaScriptEnabled());
                        assertEquals(1.5, web.getZoom(), 0.01);
                        var images = web.getEngine().getDocument().getElementsByTagName("img");
                        assertTrue(images.getLength() > 0, "Actual WebView contains the diagram");
                        var image = (org.w3c.dom.Element) images.item(0);
                        assertTrue(image.getAttribute("src").startsWith("data:image/svg+xml"));
                        capture(stage, "01-guide.png");
                        reader.showSearchMatch(new com.mmdev.codetrace.reference.SourceRange(1, 1, 1));
                        assertInstanceOf(com.mmdev.codetrace.ui.ReferenceTextPane.class, reader.getCenter());
                        open.invoke(app, sql);
                        assertInstanceOf(TypingEditor.class,
                                tabs.getSelectionModel().getSelectedItem().getContent());
                        assertEquals(1, sessions.size(), "Only the SQL source is practiced");
                        capture(stage, "02-sql.png");
                        ((DocumentTabs) field("documents").get(app)).closeAll();
                    } catch (Throwable error) {
                        failure.set(error);
                        poll.stop();
                    } finally {
                        if (poll.getStatus() == javafx.animation.Animation.Status.STOPPED) {
                            stage.hide();
                            Platform.exit();
                            finished.countDown();
                        }
                    }
                }));
                poll.setCycleCount(120);
                poll.setOnFinished(event -> {
                    failure.set(new AssertionError("Study guide did not render within 12 seconds"));
                    stage.hide();
                    Platform.exit();
                    finished.countDown();
                });
                poll.play();
            } catch (Throwable error) {
                failure.set(error);
                stage.hide();
                Platform.exit();
                finished.countDown();
            }
        });
        assertTrue(finished.await(30, TimeUnit.SECONDS), "GUI test timed out");
        if (failure.get() != null) fail("Study guide integration", failure.get());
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
