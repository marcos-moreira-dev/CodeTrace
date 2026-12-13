package com.mmdev.codetrace.ui;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ManagedWebViewsTest {
    @TempDir Path home;

    @Test void usesOneStableProductLocalPathWithoutDeletingExistingData() throws Exception {
        Path profile = ManagedWebViews.storageDirectory(home);
        assertEquals(home.toRealPath().resolve(".codetrace/webview-profile-v1"), profile);
        Path sentinel = Files.writeString(profile.resolve("localstorage/existing"), "keep");
        assertEquals(profile, ManagedWebViews.storageDirectory(home));
        assertEquals("keep", Files.readString(sentinel));
    }

    @Test void refusesNonDirectoryAndDoesNotOverwriteIt() throws Exception {
        Path profile = Files.createDirectory(home.resolve(".codetrace"));
        Path sentinel = Files.writeString(profile.resolve("webview-profile-v1"), "keep");
        assertThrows(java.io.IOException.class, () -> ManagedWebViews.storageDirectory(home));
        assertEquals("keep", Files.readString(sentinel));
    }
}
