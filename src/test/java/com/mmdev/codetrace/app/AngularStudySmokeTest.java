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

@EnabledIfSystemProperty(named = "codetrace.angularSmoke", matches = "true")
class AngularStudySmokeTest {
    @TempDir Path temp;

    @Test
    void opensActualHtmlCssAndTypescriptInTheEditor() throws Exception {
        var library = new BuiltInLibrary(temp);
        Path root = library.open(BuiltInLibrary.ANGULAR);
        CountDownLatch finished = new CountDownLatch(1);
        AtomicReference<Throwable> failure = new AtomicReference<>();
        Platform.startup(() -> Platform.setImplicitExit(false));
        Platform.runLater(() -> {
            Stage stage = new Stage();
            try {
                var app = new CodeTraceApp();
                app.start(stage);
                field("reference").set(app, root);
                Method open = CodeTraceApp.class.getDeclaredMethod("openForPractice", Path.class);
                open.setAccessible(true);
                var tabs = (TabPane) field("tabs").get(app);
                var sessions = (Map<?, ?>) field("sessions").get(app);
                open.invoke(app, root.resolve("01-landing/DISENO.md"));
                assertInstanceOf(ReadOnlyMarkdownPane.class, tabs.getSelectionModel().getSelectedItem().getContent());
                assertTrue(sessions.isEmpty());
                for (String extension : java.util.List.of("html", "css", "ts")) {
                    open.invoke(app, root.resolve("01-landing/app." + extension));
                    assertInstanceOf(TypingEditor.class, tabs.getSelectionModel().getSelectedItem().getContent());
                    assertTrue(sessions.containsKey("01-landing/app." + extension));
                    capture(stage, "angular-" + extension + ".png");
                    if ("html".equals(extension)) {
                        var editor = (TypingEditor) tabs.getSelectionModel().getSelectedItem().getContent();
                        var session = editor.session();
                        var enteredBefore = session.enteredText();
                        var caretBefore = session.caret();
                        var previous = ((AppSettings) field("settings").get(app)).editorAppearance();
                        try {
                            for (var theme : EditorAppearance.Theme.values()) {
                                editor.setEditorAppearance(new EditorAppearance(theme, true,
                                        EditorAppearance.Mode.SCOPE, EditorAppearance.Accent.AUTO));
                                assertEquals(theme == EditorAppearance.Theme.DARK,
                                        editor.getStyleClass().contains("editor-dark"));
                                assertEquals(theme == EditorAppearance.Theme.NORD,
                                        editor.getStyleClass().contains("editor-nord"));
                                assertEquals(enteredBefore, session.enteredText());
                                assertEquals(caretBefore, session.caret());
                                capture(stage, "editor-" + theme.name().toLowerCase(java.util.Locale.ROOT) + ".png");
                            }
                        } finally {
                            editor.setEditorAppearance(previous);
                        }
                    }
                }
                assertEquals(3, sessions.size());
                ((DocumentTabs) field("documents").get(app)).closeAll();
            } catch (Throwable error) {
                failure.set(error);
            } finally {
                // Finish startup before shutdown, cancel the app's background work,
                // then let pending JavaFX tasks drain on the event loop.
                stage.fireEvent(new javafx.stage.WindowEvent(stage,
                        javafx.stage.WindowEvent.WINDOW_CLOSE_REQUEST));
                stage.hide();
                var drain = new javafx.animation.PauseTransition(javafx.util.Duration.millis(1000));
                drain.setOnFinished(event -> {
                    finished.countDown();
                    Platform.exit();
                });
                drain.play();
            }
        });
        assertTrue(finished.await(30, TimeUnit.SECONDS), "Angular editor test timed out");
        if (failure.get() != null) fail("Angular editor integration", failure.get());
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
