package com.mmdev.codetrace.qa;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.prefs.Preferences;
import org.junit.jupiter.api.Test;

class QaIsolationTest {
    @Test void surefireUsesBuildHomeAndTemporaryDirectory() throws Exception {
        String configured = System.getProperty("codetrace.qa.root");
        assertNotNull(configured, "Run QA through the configured Maven fork");
        Path root = Path.of(configured).toRealPath();
        assertEquals(root, Path.of(System.getProperty("user.home")).toRealPath());
        assertEquals(root, Path.of(System.getProperty("java.io.tmpdir")).toRealPath());
        Path probe = Files.createTempFile("qa-isolation-", ".tmp");
        try {
            assertEquals(root, probe.getParent().toRealPath());
        } finally {
            Files.deleteIfExists(probe);
        }
    }

    @Test void preferenceFactoryIsInMemoryAndSupportsRoundTripAndRemoval() throws Exception {
        assertEquals(MemoryPreferencesFactory.class.getName(),
                System.getProperty("java.util.prefs.PreferencesFactory"));
        Preferences user = Preferences.userRoot();
        Preferences system = Preferences.systemRoot();
        assertTrue(user.getClass().getName().startsWith(MemoryPreferencesFactory.class.getName()));
        assertNotSame(user, system);
        String name = "codetrace-isolation-" + UUID.randomUUID();
        Preferences child = user.node(name);
        try {
            child.putBoolean("cue", true);
            child.flush();
            assertTrue(user.node(name).getBoolean("cue", false));
            assertFalse(system.nodeExists(name));
        } finally {
            child.removeNode();
        }
        assertFalse(user.nodeExists(name));
    }
}
