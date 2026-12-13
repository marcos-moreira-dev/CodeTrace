package com.mmdev.codetrace.qa;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javafx.application.Platform;
import javafx.concurrent.Worker;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

/** Exercises the same explicit WebEngine profile policy as the product. */
@EnabledIfSystemProperty(named = "codetrace.webviewProbe", matches = "true")
class WebViewLifecycleProbeTest {
    @Test void localPreviewEnginesLoadAndClose() throws Exception {
        Path evidence = Path.of(System.getProperty("codetrace.qa.root"), "qa-webview");
        Files.createDirectories(evidence);
        var finished = new CountDownLatch(1);
        var failure = new AtomicReference<Throwable>();
        Platform.startup(() -> {
            Platform.setImplicitExit(false);
            Stage stage = new Stage();
            try {
                var markdown = com.mmdev.codetrace.ui.ManagedWebViews.create();
                var image = com.mmdev.codetrace.ui.ManagedWebViews.create();
                assertNotNull(markdown);
                assertNotNull(image);
                Path expected = Path.of(System.getProperty("user.home")).toRealPath()
                        .resolve(".codetrace/webview-profile-v1");
                assertEquals(expected, markdown.getEngine().getUserDataDirectory().toPath());
                assertEquals(expected, image.getEngine().getUserDataDirectory().toPath());
                stage.setScene(new Scene(new VBox(markdown, image), 640, 480));
                stage.show();
                var remaining = new java.util.concurrent.atomic.AtomicInteger(2);
                var evidenceText = new StringBuilder("user.home=")
                        .append(System.getProperty("user.home")).append('\n')
                        .append("java.io.tmpdir=").append(System.getProperty("java.io.tmpdir")).append('\n')
                        .append("JavaFX=").append(System.getProperty("javafx.runtime.version")).append('\n');
                java.util.function.BiConsumer<String, WebView> observe = (name, view) ->
                    view.getEngine().getLoadWorker().stateProperty().addListener((obs, old, state) -> {
                        if (state == Worker.State.FAILED) {
                            failure.compareAndSet(null, new AssertionError(name + " failed",
                                    view.getEngine().getLoadWorker().getException()));
                            finished.countDown();
                        }
                        if (state != Worker.State.SUCCEEDED || remaining.get() <= 0) return;
                        try {
                            assertFalse(view.getEngine().isJavaScriptEnabled());
                            assertNotNull(view.getEngine().getDocument());
                            evidenceText.append(name).append(".userDataDirectory=")
                                    .append(view.getEngine().getUserDataDirectory()).append('\n');
                            evidenceText.append(name).append(".state=").append(state).append('\n');
                            if (remaining.decrementAndGet() == 0) {
                                // Match the application disposal contract: clear content, detach views.
                                Platform.runLater(() -> {
                                    try {
                                        markdown.getEngine().loadContent("", "text/html");
                                        image.getEngine().loadContent("", "text/html");
                                        stage.setScene(null);
                                        stage.close();
                                        Files.writeString(evidence.resolve("engine-observation.txt"), evidenceText);
                                    } catch (Throwable issue) { failure.compareAndSet(null, issue); }
                                    finally { finished.countDown(); Platform.exit(); }
                                });
                            }
                        } catch (Throwable issue) {
                            failure.compareAndSet(null, issue);
                            finished.countDown();
                        }
                    });
                observe.accept("markdown", markdown);
                observe.accept("image", image);
                markdown.getEngine().loadContent("<html><body><h1>CodeTrace QA</h1><p>Local preview</p></body></html>", "text/html");
                image.getEngine().loadContent("<html><body><img alt='local' src='data:image/gif;base64,R0lGODlhAQABAIAAAAAAAP///yH5BAEAAAAALAAAAAABAAEAAAIBRAA7'></body></html>", "text/html");
            } catch (Throwable issue) {
                failure.compareAndSet(null, issue);
                finished.countDown();
                Platform.exit();
            }
        });
        try {
            assertTrue(finished.await(30, TimeUnit.SECONDS), "WebView probe timed out");
            if (failure.get() != null) throw new AssertionError("WebView probe failed", failure.get());
            assertTrue(Files.isRegularFile(evidence.resolve("engine-observation.txt")));
        } finally { Platform.exit(); }
    }
}
