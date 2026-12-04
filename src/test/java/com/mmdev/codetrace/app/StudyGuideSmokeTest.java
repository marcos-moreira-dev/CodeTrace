package com.mmdev.codetrace.app;

import com.mmdev.codetrace.library.BuiltInLibrary;
import com.mmdev.codetrace.ui.DocumentTabs;
import com.mmdev.codetrace.ui.ReadOnlyMarkdownPane;
import com.mmdev.codetrace.ui.TypingEditor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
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
                        open.invoke(app, sql);
                        assertInstanceOf(TypingEditor.class,
                                tabs.getSelectionModel().getSelectedItem().getContent());
                        assertEquals(1, sessions.size(), "Only the SQL source is practiced");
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

    private static Field field(String name) throws Exception {
        Field field = CodeTraceApp.class.getDeclaredField(name);
        field.setAccessible(true);
        return field;
    }
}
