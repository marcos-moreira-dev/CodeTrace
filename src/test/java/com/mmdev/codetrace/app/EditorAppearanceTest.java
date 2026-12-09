package com.mmdev.codetrace.app;

import java.util.UUID;
import java.util.prefs.Preferences;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EditorAppearanceTest {
    @Test void settingsRoundTripAndInvalidValuesFallBack() throws Exception {
        Preferences isolated = Preferences.userRoot().node(
                "codetrace-test-appearance-" + UUID.randomUUID());
        try {
            assertEquals(EditorAppearance.DEFAULT, EditorAppearance.load(isolated));
            var configured = new EditorAppearance(EditorAppearance.Theme.NORD, false,
                    EditorAppearance.Mode.ADJACENT, EditorAppearance.Accent.PURPLE, 40);
            configured.save(isolated);
            assertEquals(configured, EditorAppearance.load(isolated));
            assertEquals(0.28, configured.commentOpacity(0.70), 1e-9);
            isolated.putInt("editor.commentOpacity", 130);
            assertEquals(100, EditorAppearance.load(isolated).commentOpacityPercent());
            isolated.putInt("editor.commentOpacity", -5);
            assertEquals(0, EditorAppearance.load(isolated).commentOpacityPercent());
            isolated.put("editor.theme", "unknown-theme");
            assertEquals(EditorAppearance.Theme.CLASSIC, EditorAppearance.load(isolated).theme());
        } finally {
            isolated.removeNode();
        }
    }

    @Test void relativeOpacityPreservesOldConstructorAndValidatesBounds() {
        var original = new EditorAppearance(EditorAppearance.Theme.CLASSIC, true,
                EditorAppearance.Mode.SCOPE, EditorAppearance.Accent.AUTO);
        assertEquals(100, original.commentOpacityPercent());
        assertEquals(0.70, original.commentOpacity(0.70), 1e-9);
        var hidden = new EditorAppearance(EditorAppearance.Theme.CLASSIC, true,
                EditorAppearance.Mode.SCOPE, EditorAppearance.Accent.AUTO, 0);
        assertEquals(0.0, hidden.commentOpacity(0.70), 1e-9);
        assertThrows(IllegalArgumentException.class, () -> new EditorAppearance(
                EditorAppearance.Theme.CLASSIC, true, EditorAppearance.Mode.SCOPE,
                EditorAppearance.Accent.AUTO, -1));
        assertThrows(IllegalArgumentException.class, () -> new EditorAppearance(
                EditorAppearance.Theme.CLASSIC, true, EditorAppearance.Mode.SCOPE,
                EditorAppearance.Accent.AUTO, 101));
    }

    @Test void settingsCopiesPreserveAppearance() {
        var appearance = new EditorAppearance(EditorAppearance.Theme.DARK, true,
                EditorAppearance.Mode.ADJACENT, EditorAppearance.Accent.GOLD, 25);
        var settings = new AppSettings("Monospace", 18, true, "LATAM", false,
                70, false, true, true, true, AppSettings.DEFAULT_GRAPH_MODE, appearance);
        assertEquals(appearance, settings.withLayout("US").editorAppearance());
        assertEquals(appearance, settings.withTurbo(true).editorAppearance());
        assertEquals(appearance, settings.withCompletionDialog(false).editorAppearance());
        assertEquals(appearance, settings.withReadOnlyNotice(false).editorAppearance());
        assertEquals(appearance, settings.withGraphLayoutMode(AppSettings.DEFAULT_GRAPH_MODE).editorAppearance());
    }
}
