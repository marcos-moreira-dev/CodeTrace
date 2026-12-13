package com.mmdev.codetrace.ui;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import javafx.scene.web.WebView;

/**
 * All read-only web previews use one explicit product-local storage path.
 * No deletion, no adoption of Java's default shared profile. If the path
 * cannot be verified, the caller falls back to source or an error message.
 */
public final class ManagedWebViews {
    private ManagedWebViews() {}

    /** Must be called on the JavaFX application thread. */
    public static WebView create() {
        try {
            Path directory = storageDirectory(Path.of(System.getProperty("user.home")));
            WebView view = new WebView();
            view.setContextMenuEnabled(false);
            var engine = view.getEngine();
            engine.setJavaScriptEnabled(false);
            engine.setUserDataDirectory(directory.toFile());
            // JavaFX 21 continues without local user data on a storage error
            // if this property is not changed by the error handler.
            engine.setOnError(event -> System.err.println("[CodeTrace/WebView] "
                    + event.getEventType() + ": " + event.getMessage()));
            return view;
        } catch (IOException | RuntimeException unavailable) {
            System.err.println("[CodeTrace/WebView] Preview storage unavailable: "
                    + unavailable.getMessage());
            return null;
        }
    }

    static Path storageDirectory(Path home) throws IOException {
        Path realHome = home.toRealPath();
        requireDirectory(realHome);
        Path profile = childDirectory(realHome, ".codetrace");
        Path storage = childDirectory(profile, "webview-profile-v1");
        // Inspect the known directory used by JavaFX localStorage and any
        // existing direct entries; refuse known redirects rather than follow.
        childDirectory(storage, "localstorage");
        inspectOrdinaryTree(storage, 0, new int[]{0});
        return storage;
    }

    private static Path childDirectory(Path parent, String name) throws IOException {
        requireDirectory(parent);
        Path child = parent.resolve(name);
        try { Files.createDirectory(child); }
        catch (java.nio.file.FileAlreadyExistsException exists) { /* validate below */ }
        requireDirectory(child);
        return child;
    }

    private static void requireDirectory(Path path) throws IOException {
        BasicFileAttributes a = Files.readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
        if (!a.isDirectory() || a.isSymbolicLink() || a.isOther() || !path.equals(path.toRealPath()))
            throw new IOException("Unsafe WebView directory: " + path);
    }

    private static void inspectOrdinaryTree(Path folder, int depth, int[] count) throws IOException {
        if (depth > 8) throw new IOException("WebView profile depth exceeded");
        requireDirectory(folder);
        try (var entries = Files.newDirectoryStream(folder)) {
            for (Path entry : entries) {
                if (++count[0] > 1024) throw new IOException("WebView profile limit exceeded");
                var a = Files.readAttributes(entry, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
                if (a.isSymbolicLink() || a.isOther() || !entry.equals(entry.toRealPath()))
                    throw new IOException("Unsafe WebView entry: " + entry);
                if (a.isDirectory()) inspectOrdinaryTree(entry, depth + 1, count);
                else if (!a.isRegularFile()) throw new IOException("Unsafe WebView entry: " + entry);
            }
        }
    }
}
