package com.mmdev.codetrace.lifecycle;

import static org.junit.jupiter.api.Assertions.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.prefs.Preferences;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ProfilePreferencesMaintenanceTest {
    @TempDir Path temp;
    @Test void backsUpAndResetsOnlyKnownGlobalKeysThenRestores() throws Exception {
        Preferences root = Preferences.userRoot().node("qa-" + UUID.randomUUID());
        try {
            var app = root.node("app");
            var reference = root.node("reference");
            app.put("editor.font", "Prueba");
            app.putBoolean("practice.errorTypingSound", true);
            app.put("future.setting", "keep");
            reference.put("excluded-abc", "project");
            root.node("commands").putBoolean("confirmRealFileExecution", false);
            root.node("other").put("sentinel", "keep");
            Path personal = Files.writeString(temp.resolve("personal.ctrace"), "keep");
            var maintenance = new ProfilePreferencesMaintenance(root);
            Path backup = maintenance.backupAndReset(temp.toRealPath());
            assertTrue(Files.isRegularFile(backup));
            assertNull(app.get("editor.font", null));
            assertNull(app.get("practice.errorTypingSound", null));
            assertNull(root.node("commands").get("confirmRealFileExecution", null));
            assertEquals("keep", app.get("future.setting", ""));
            assertEquals("project", reference.get("excluded-abc", ""));
            assertEquals("keep", root.node("other").get("sentinel", ""));
            assertEquals("keep", Files.readString(personal));
            maintenance.restore(backup);
            assertEquals("Prueba", app.get("editor.font", ""));
            assertTrue(app.getBoolean("practice.errorTypingSound", false));
            assertFalse(root.node("commands").getBoolean("confirmRealFileExecution", true));
            maintenance.restore(backup);
            app.put("editor.font", "new");
            assertThrows(java.io.IOException.class, () -> maintenance.restore(backup));
            assertEquals("new", app.get("editor.font", ""));
        } finally { root.removeNode(); Preferences.userRoot().flush(); }
    }

    @Test void foreignKeysInBackupAreRejectedBeforeMutation() throws Exception {
        Preferences root = Preferences.userRoot().node("qa-" + UUID.randomUUID());
        try {
            Path bad = Files.writeString(temp.resolve("bad.properties"),
                    "format=codetrace.preferences.v1\napp/editor.font=sample\nother/sentinel=no\n");
            var maintenance = new ProfilePreferencesMaintenance(root);
            assertThrows(java.io.IOException.class, () -> maintenance.restore(bad.toRealPath()));
            assertFalse(root.nodeExists("app"));
        } finally { root.removeNode(); Preferences.userRoot().flush(); }
    }
}
